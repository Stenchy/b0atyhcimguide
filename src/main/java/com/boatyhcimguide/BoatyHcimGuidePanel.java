package com.boatyhcimguide;

import com.boatyhcimguide.data.GuideDataLoader;
import com.boatyhcimguide.model.Episode;
import com.boatyhcimguide.model.Bank;
import com.boatyhcimguide.model.Task;
import com.boatyhcimguide.ui.EpisodePanel;
import lombok.extern.slf4j.Slf4j;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.ui.PluginPanel;
import net.runelite.client.ui.ColorScheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

@Slf4j
public class BoatyHcimGuidePanel extends PluginPanel
{
    private final BoatyHcimGuidePlugin plugin;
    private final BoatyHcimGuideConfig config;
    private final ConfigManager configManager;
    
    private List<Episode> episodes;
    private JPanel contentPanel;
    private JProgressBar overallProgressBar;
    private JLabel progressLabel;
    
    public BoatyHcimGuidePanel(BoatyHcimGuidePlugin plugin, BoatyHcimGuideConfig config)
    {
        this.plugin = plugin;
        this.config = config;
        this.configManager = plugin.getClient().getConfigManager();
        
        setBackground(ColorScheme.DARK_GRAY_COLOR);
        setLayout(new BorderLayout());
        
        init();
    }
    
    private void init()
    {
        episodes = GuideDataLoader.loadGuideData();
        loadProgress();
        
        // Header with progress bar
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);
        
        // Main content area
        contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(ColorScheme.DARK_GRAY_COLOR);
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        
        // Create episode panels
        for (Episode episode : episodes)
        {
            EpisodePanel episodePanel = new EpisodePanel(episode, this);
            contentPanel.add(episodePanel);
            contentPanel.add(Box.createVerticalStrut(5));
        }
        
        // Scroll pane for content
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(null);
        scrollPane.setBackground(ColorScheme.DARK_GRAY_COLOR);
        
        add(scrollPane, BorderLayout.CENTER);
        
        updateProgress();
    }
    
    private JPanel createHeaderPanel()
    {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ColorScheme.DARKER_GRAY_COLOR);
        headerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Title
        JLabel titleLabel = new JLabel("B0aty HCIM Guide V3");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Progress bar
        overallProgressBar = new JProgressBar(0, 100);
        overallProgressBar.setStringPainted(true);
        overallProgressBar.setForeground(ColorScheme.PROGRESS_COMPLETE_COLOR);
        overallProgressBar.setBackground(ColorScheme.PROGRESS_INPROGRESS_COLOR);
        
        // Progress label
        progressLabel = new JLabel("0 / 0 tasks completed (0.0%)");
        progressLabel.setForeground(Color.WHITE);
        progressLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        progressLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        headerPanel.add(titleLabel, BorderLayout.NORTH);
        if (config.showProgressBar())
        {
            headerPanel.add(overallProgressBar, BorderLayout.CENTER);
            headerPanel.add(progressLabel, BorderLayout.SOUTH);
        }
        
        return headerPanel;
    }
    
    public void updateProgress()
    {
        int totalTasks = 0;
        int completedTasks = 0;
        
        for (Episode episode : episodes)
        {
            totalTasks += episode.getTotalTaskCount();
            completedTasks += episode.getCompletedTaskCount();
        }
        
        double percentage = totalTasks > 0 ? (double) completedTasks / totalTasks * 100.0 : 0.0;
        
        overallProgressBar.setValue((int) percentage);
        overallProgressBar.setString(String.format("%.1f%%", percentage));
        progressLabel.setText(String.format("%d / %d tasks completed (%.1f%%)", 
            completedTasks, totalTasks, percentage));
        
        saveProgress();
    }
    
    public void onTaskToggled(Task task, Episode episode, Bank bank)
    {
        String key = String.format("task_%s_%s_%s", 
            episode.getName().replaceAll("[^a-zA-Z0-9]", "_"),
            bank.getName().replaceAll("[^a-zA-Z0-9]", "_"),
            task.getDescription().replaceAll("[^a-zA-Z0-9]", "_").substring(0, Math.min(50, task.getDescription().length())));
        
        configManager.setConfiguration("boatyhcimguide", key, task.isCompleted());
        updateProgress();
        
        // Auto-collapse if enabled and bank is completed
        if (config.autoCollapse() && bank.isCompleted())
        {
            bank.setExpanded(false);
            refreshUI();
        }
    }
    
    private void loadProgress()
    {
        for (Episode episode : episodes)
        {
            for (Bank bank : episode.getBanks())
            {
                for (Task task : bank.getTasks())
                {
                    String key = String.format("task_%s_%s_%s", 
                        episode.getName().replaceAll("[^a-zA-Z0-9]", "_"),
                        bank.getName().replaceAll("[^a-zA-Z0-9]", "_"),
                        task.getDescription().replaceAll("[^a-zA-Z0-9]", "_").substring(0, Math.min(50, task.getDescription().length())));
                    
                    Boolean completed = configManager.getConfiguration("boatyhcimguide", key, Boolean.class);
                    if (completed != null)
                    {
                        task.setCompleted(completed);
                    }
                }
            }
        }
    }
    
    private void saveProgress()
    {
        // Progress is saved automatically when tasks are toggled
    }
    
    public void refreshUI()
    {
        SwingUtilities.invokeLater(() -> {
            contentPanel.revalidate();
            contentPanel.repaint();
        });
    }
    
    public BoatyHcimGuideConfig getConfig()
    {
        return config;
    }
}
