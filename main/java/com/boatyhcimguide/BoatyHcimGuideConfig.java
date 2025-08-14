package com.boatyhcimguide;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("boatyhcimguide")
public interface BoatyHcimGuideConfig extends Config
{
    @ConfigItem(
        keyName = "showProgressBar",
        name = "Show Progress Bar",
        description = "Display overall progress bar at the top of the panel"
    )
    default boolean showProgressBar()
    {
        return true;
    }

    @ConfigItem(
        keyName = "autoCollapse",
        name = "Auto-collapse completed sections",
        description = "Automatically collapse sections when all tasks are completed"
    )
    default boolean autoCollapse()
    {
        return false;
    }

    @ConfigItem(
        keyName = "showTaskNumbers",
        name = "Show task numbers",
        description = "Display bank numbers and task indices"
    )
    default boolean showTaskNumbers()
    {
        return true;
    }

    @ConfigItem(
        keyName = "compactMode",
        name = "Compact mode",
        description = "Use smaller text and spacing to fit more content"
    )
    default boolean compactMode()
    {
        return false;
    }

    @ConfigItem(
        keyName = "resetProgress",
        name = "Reset all progress",
        description = "Clear all completed tasks (requires restart)"
    )
    default boolean resetProgress()
    {
        return false;
    }
}
