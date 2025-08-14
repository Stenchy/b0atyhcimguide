package com.boatyhcimguide;

import com.google.inject.Provides;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.ClientToolbar;
import net.runelite.client.ui.NavigationButton;
import net.runelite.client.util.ImageUtil;

import javax.inject.Inject;
import java.awt.image.BufferedImage;
import java.awt.*;

@Slf4j
@PluginDescriptor(
    name = "B0aty HCIM Guide",
    description = "A comprehensive checklist for B0aty's HCIM Guide V3",
    tags = {"guide", "hcim", "checklist", "ironman", "b0aty"}
)
public class BoatyHcimGuidePlugin extends Plugin
{
    @Inject
    private Client client;

    @Inject
    private BoatyHcimGuideConfig config;

    @Inject
    private ClientToolbar clientToolbar;

    private BoatyHcimGuidePanel panel;
    private NavigationButton navButton;

    @Override
    protected void startUp() throws Exception
    {
        log.info("B0aty HCIM Guide plugin started!");
        
        panel = new BoatyHcimGuidePanel(this, config);
        
        // Create a simple default icon if the resource doesn't exist
        BufferedImage icon;
        try {
            icon = ImageUtil.loadImageResource(getClass(), "/icon.png");
        } catch (Exception e) {
            // Create a simple default icon
            icon = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = icon.createGraphics();
            g.setColor(Color.ORANGE);
            g.fillRect(0, 0, 16, 16);
            g.setColor(Color.BLACK);
            g.drawString("B", 4, 12);
            g.dispose();
        }
        
        navButton = NavigationButton.builder()
            .tooltip("B0aty HCIM Guide")
            .icon(icon)
            .priority(5)
            .panel(panel)
            .build();
            
        clientToolbar.addNavigation(navButton);
    }

    @Override
    protected void shutDown() throws Exception
    {
        log.info("B0aty HCIM Guide plugin stopped!");
        clientToolbar.removeNavigation(navButton);
    }

    @Provides
    BoatyHcimGuideConfig provideConfig(ConfigManager configManager)
    {
        return configManager.getConfig(BoatyHcimGuideConfig.class);
    }
    
    public Client getClient()
    {
        return client;
    }
}
