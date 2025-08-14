package com.boatyhcimguide.ui;

import com.boatyhcimguide.BoatyHcimGuidePanel;
import com.boatyhcimguide.model.Bank;
import com.boatyhcimguide.model.Episode;
import com.boatyhcimguide.model.Task;
import net.runelite.client.ui.ColorScheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class BankPanel extends JPanel
{
    private final Bank bank;
    private final Episode episode;
    private final BoatyHcimGuidePanel parentPanel;
    
    private JPanel headerPanel;
    private JPanel contentPanel;
    private JLabel titleLabel;
    private JLabel progressLabel;
    private boolean isExpanded;
    
    public BankPanel(Bank bank, Episode episode, BoatyHcimGuidePanel parentPanel)
    {
        this.bank = bank;
        this.episode = episode;
        this.parentPanel = parentPanel;
        this.isExpanded = bank.isExpanded();
        
        setLayout(new BorderLayout());
        setBackground(ColorScheme.DARK_GRAY_COLOR);
        setBorder(BorderFactory.createLineBorder(ColorScheme.MEDIUM_GRAY_COLOR.darker(), 1));
        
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
        contentPanel.setBorder(new EmptyBorder(5, 15, 5, 5));
        
        // Add task checkboxes
        for (Task task : bank.getTasks())
        {
            TaskCheckbox taskCheckbox = new TaskCheckbox(task, bank, episode, parentPanel);
            contentPanel.add(taskCheckbox);
            contentPanel.add(Box.createVerticalStrut(2));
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
        header.setBackground(ColorScheme.DARK_GRAY_COLOR);
        header.setBorder(new EmptyBorder(6, 15, 6, 10));
        header.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // Left side - expand/collapse icon and title
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        leftPanel.setBackground(ColorScheme.DARK_GRAY_COLOR);
        
        // Expand/collapse icon
        JLabel expandIcon = new JLabel(isExpanded ? "▼" : "▶");
        expandIcon.setForeground(Color.LIGHT_GRAY);
        expandIcon.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 10));
        expandIcon.setBorder(new EmptyBorder(0, 0, 0, 6));
        
        // Title
        titleLabel = new JLabel(bank.getName());
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        
        leftPanel.add(expandIcon);
        leftPanel.add(titleLabel);
        
        // Right side - progress info
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        rightPanel.setBackground(ColorScheme.DARK_GRAY_COLOR);
        
        progressLabel = new JLabel();
        progressLabel.setForeground(Color.LIGHT_GRAY);
        progressLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 10));
        
        rightPanel.add(progressLabel);
        
        header.add(leftPanel, BorderLayout.WEST);
        header.add(rightPanel, BorderLayout.EAST);
        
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
                header.setBackground(ColorScheme.DARK_GRAY_HOVER_COLOR);
                leftPanel.setBackground(ColorScheme.DARK_GRAY_HOVER_COLOR);
                rightPanel.setBackground(ColorScheme.DARK_GRAY_HOVER_COLOR);
            }
            
            @Override
            public void mouseExited(MouseEvent e)
            {
                header.setBackground(ColorScheme.DARK_GRAY_COLOR);
                leftPanel.setBackground(ColorScheme.DARK_GRAY_COLOR);
                rightPanel.setBackground(ColorScheme.DARK_GRAY_COLOR);
            }
        });
        
        return header;
    }
    
    private void toggleExpanded()
    {
        isExpanded = !isExpanded;
        bank.setExpanded(isExpanded);
        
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
        int completed = bank.getCompletedTaskCount();
        int total = bank.getTotalTaskCount();
        double percentage = bank.getCompletionPercentage();
        
        progressLabel.setText(String.format("%d/%d", completed, total));
        
        // Update title colour based on completion
        if (bank.isCompleted())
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
