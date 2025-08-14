package com.boatyhcimguide.ui;

import com.boatyhcimguide.BoatyHcimGuidePanel;
import com.boatyhcimguide.model.Bank;
import com.boatyhcimguide.model.Episode;
import com.boatyhcimguide.model.Task;
import net.runelite.client.ui.ColorScheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TaskCheckbox extends JPanel
{
    private final Task task;
    private final Bank bank;
    private final Episode episode;
    private final BoatyHcimGuidePanel parentPanel;
    
    private JCheckBox checkbox;
    private JLabel taskLabel;
    
    public TaskCheckbox(Task task, Bank bank, Episode episode, BoatyHcimGuidePanel parentPanel)
    {
        this.task = task;
        this.bank = bank;
        this.episode = episode;
        this.parentPanel = parentPanel;
        
        setLayout(new BorderLayout());
        setBackground(ColorScheme.DARK_GRAY_COLOR);
        setBorder(new EmptyBorder(2, 5, 2, 5));
        
        init();
    }
    
    private void init()
    {
        // Checkbox
        checkbox = new JCheckBox();
        checkbox.setSelected(task.isCompleted());
        checkbox.setBackground(ColorScheme.DARK_GRAY_COLOR);
        checkbox.setForeground(Color.WHITE);
        checkbox.setFocusPainted(false);
        
        // Task label
        taskLabel = new JLabel(formatTaskText(task.getDescription()));
        taskLabel.setForeground(getTaskColor());
        taskLabel.setFont(getTaskFont());
        
        // Add components
        add(checkbox, BorderLayout.WEST);
        add(taskLabel, BorderLayout.CENTER);
        
        // Add action listener
        checkbox.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                task.setCompleted(checkbox.isSelected());
                updateAppearance();
                
                // Notify parent panel
                parentPanel.onTaskToggled(task, episode, bank);
                
                // Update parent components
                updateParentProgress();
            }
        });
        
        updateAppearance();
    }
    
    private String formatTaskText(String description)
    {
        // Wrap long text
        if (description.length() > 80)
        {
            return "<html><div style='width: 200px;'>" + description + "</div></html>";
        }
        return description;
    }
    
    private Color getTaskColor()
    {
        if (task.isCompleted())
        {
            return ColorScheme.PROGRESS_COMPLETE_COLOR;
        }
        
        // Colour based on task type
        switch (task.getType().toLowerCase())
        {
            case "quest":
                return new Color(255, 215, 0); // Gold
            case "skill":
                return new Color(100, 149, 237); // Cornflower blue
            case "diary":
                return new Color(50, 205, 50); // Lime green
            case "combat":
                return new Color(220, 20, 60); // Crimson
            case "item":
                return new Color(255, 165, 0); // Orange
            case "setting":
                return new Color(147, 112, 219); // Medium slate blue
            default:
                return Color.WHITE;
        }
    }
    
    private Font getTaskFont()
    {
        int fontSize = parentPanel.getConfig().compactMode() ? 10 : 11;
        int style = task.isCompleted() ? Font.ITALIC : Font.PLAIN;
        return new Font(Font.SANS_SERIF, style, fontSize);
    }
    
    private void updateAppearance()
    {
        taskLabel.setForeground(getTaskColor());
        taskLabel.setFont(getTaskFont());
        
        if (task.isCompleted())
        {
            // Strike-through effect for completed tasks
            String text = taskLabel.getText();
            if (!text.startsWith("<html>"))
            {
                taskLabel.setText("<html><strike>" + text + "</strike></html>");
            }
            else if (!text.contains("<strike>"))
            {
                text = text.replace("<div", "<strike><div");
                text = text.replace("</div>", "</div></strike>");
                taskLabel.setText(text);
            }
        }
        else
        {
            // Remove strike-through for uncompleted tasks
            String text = taskLabel.getText();
            if (text.contains("<strike>"))
            {
                text = text.replace("<strike>", "").replace("</strike>", "");
                taskLabel.setText(text);
            }
        }
        
        repaint();
    }
    
    private void updateParentProgress()
    {
        // Find and update the parent BankPanel
        Container parent = getParent();
        while (parent != null && !(parent instanceof BankPanel))
        {
            parent = parent.getParent();
        }
        if (parent instanceof BankPanel)
        {
            ((BankPanel) parent).updateProgress();
        }
        
        // Find and update the parent EpisodePanel
        parent = getParent();
        while (parent != null && !(parent instanceof EpisodePanel))
        {
            parent = parent.getParent();
        }
        if (parent instanceof EpisodePanel)
        {
            ((EpisodePanel) parent).updateProgress();
        }
    }
}
