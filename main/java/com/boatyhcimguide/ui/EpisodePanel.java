package com.boatyhcimguide.ui;

import com.boatyhcimguide.BoatyHcimGuidePanel;
import com.boatyhcimguide.model.Episode;
import com.boatyhcimguide.model.Bank;
import net.runelite.client.ui.ColorScheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class EpisodePanel extends JPanel
{
    private final Episode episode;
    private final BoatyHcimGuidePanel parentPanel;
    
    private JPanel headerPanel;
    private JPanel contentPanel;
    private JLabel titleLabel;
    private JLabel progressLabel;
    private JProgressBar progressBar;
    private boolean isExpanded;
    
    public EpisodePanel(Episode episode, BoatyHcimGuidePanel parentPanel)
    {
        this.episode = episode;
        this.parentPanel = parentPanel;
        this.isExpanded = episode.isExpanded();
        
        setLayout(new BorderLayout());
        setBackground(ColorScheme.DARKER_GRAY_COLOR);
        setBorder(BorderFactory.createLineBorder(ColorScheme.MEDIUM_GRAY_COLOR, 1));
        
        init();
    }
    
    private void init()
    {
        // Header panel (always visible)
        headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);
        
        // Content panel (collapsible)
        contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(ColorScheme.DARK_GRAY_COLOR);
        contentPanel.setBorder(new EmptyBorder(5, 10, 5, 10));
        
        // Add bank panels
        for (Bank bank : episode.getBanks())
        {
            BankPanel bankPanel = new BankPanel(bank, episode, parentPanel);
            contentPanel.add(bankPanel);
            contentPanel.add(Box.createVerticalStrut(3));
        }
        
        if (isExpanded)
        {
            add(contentPanel, BorderLayout.CENTER);
        }
        
        updateProgress();
    }
    
    private JPanel createHeaderPanel()
    {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(ColorScheme.DARKER_GRAY_COLOR);
        header.setBorder(new EmptyBorder(8, 10, 8, 10));
        header.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // Left side - expand/collapse icon and title
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        leftPanel.setBackground(ColorScheme.DARKER_GRAY_COLOR);
        
        // Expand/collapse icon
        JLabel expandIcon = new JLabel(isExpanded ? "▼" : "▶");
        expandIcon.setForeground(Color.WHITE);
        expandIcon.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        expandIcon.setBorder(new EmptyBorder(0, 0, 0, 8));
        
        // Title
        titleLabel = new JLabel(episode.getName());
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        
        leftPanel.add(expandIcon);
        leftPanel.add(titleLabel);
        
        // Right side - progress info
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        rightPanel.setBackground(ColorScheme.DARKER_GRAY_COLOR);
        
        progressLabel = new JLabel();
        progressLabel.setForeground(Color.LIGHT_GRAY);
        progressLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        
        rightPanel.add(progressLabel);
        
        header.add(leftPanel, BorderLayout.WEST);
        header.add(rightPanel, BorderLayout.EAST);
        
        // Progress bar (if enabled in config)
        if (parentPanel.getConfig().showProgressBar())
        {
            progressBar = new JProgressBar(0, 100);
            progressBar.setStringPainted(false);
            progressBar.setPreferredSize(new Dimension(0, 4));
            progressBar.setForeground(ColorScheme.PROGRESS_COMPLETE_COLOR);
            progressBar.setBackground(ColorScheme.PROGRESS_INPROGRESS_COLOR);
            
            header.add(progressBar, BorderLayout.SOUTH);
        }
        
        // Click handler for expand/collapse
        header.addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseClicked(MouseEvent e)
            {
                toggleExpanded();
            }
            
            @Override
            public void mouseEntered(MouseEvent e)
            {
                header.setBackground(ColorScheme.DARKER_GRAY_HOVER_COLOR);
                leftPanel.setBackground(ColorScheme.DARKER_GRAY_HOVER_COLOR);
                rightPanel.setBackground(ColorScheme.DARKER_GRAY_HOVER_COLOR);
            }
            
            @Override
            public void mouseExited(MouseEvent e)
            {
                header.setBackground(ColorScheme.DARKER_GRAY_COLOR);
                leftPanel.setBackground(ColorScheme.DARKER_GRAY_COLOR);
                rightPanel.setBackground(ColorScheme.DARKER_GRAY_COLOR);
            }
        });
        
        return header;
    }
    
    private void toggleExpanded()
    {
        isExpanded = !isExpanded;
        episode.setExpanded(isExpanded);
        
        // Update expand icon
        Component expandIcon = ((JPanel) headerPanel.getComponent(0)).getComponent(0);
        if (expandIcon instanceof JLabel)
        {
            ((JLabel) expandIcon).setText(isExpanded ? "▼" : "▶");
        }
        
        // Show/hide content
        if (isExpanded)
        {
            add(contentPanel, BorderLayout.CENTER);
        }
        else
        {
            remove(contentPanel);
        }
        
        revalidate();
        repaint();
        
        // Update parent
        parentPanel.refreshUI();
    }
    
    public void updateProgress()
    {
        int completed = episode.getCompletedTaskCount();
        int total = episode.getTotalTaskCount();
        double percentage = episode.getCompletionPercentage();
        
        progressLabel.setText(String.format("%d/%d (%.0f%%)", completed, total, percentage));
        
        if (progressBar != null)
        {
            progressBar.setValue((int) percentage);
        }
        
        // Update title colour based on completion
        if (episode.isCompleted())
        {
            titleLabel.setForeground(ColorScheme.PROGRESS_COMPLETE_COLOR);
        }
        else if (completed > 0)
        {
            titleLabel.setForeground(ColorScheme.PROGRESS_INPROGRESS_COLOR);
        }
        else
        {
            titleLabel.setForeground(Color.WHITE);
        }
    }
}
