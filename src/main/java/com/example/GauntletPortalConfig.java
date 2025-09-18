package com.example;

import net.runelite.client.config.*;

import java.awt.*;

@ConfigGroup("example")
public interface GauntletPortalConfig extends Config
{
	@Alpha
	@ConfigItem(
			keyName = "outlineColor",
			name = "Outline Color",
			description = "Color of the outline",
			position = 1
	)
	default Color outlineColor() { return new Color(0, 255, 255, 200); }

	@Range(min = 1, max = 6)
	@ConfigItem(
			keyName = "strokeWidth",
			name = "Outline Width",
			description = "Line width of outline",
			position = 2
	)
	default int strokeWidth() { return 2; }

	@Alpha
	@ConfigItem(
			keyName = "fillColor",
			name = "Fill Color",
			description = "Color of the fill",
			position = 3
	)
	default Color fillColor() { return new Color(0, 255, 255, 40); }

	@Range(min = 0, max = 225)
	@ConfigItem(
			keyName = "fillColorOpacity",
			name = "Fill Color Opacity",
			description = "Sets opacity of fill color",
			position = 4
	)
	default int fillOpacity() { return 40; }

	// outline color for chest (empty) -> rename, too long
	@Alpha
	@ConfigItem(
			keyName = "chestOutlineEmpty",
			name = "Chest Outline Empty Color",
			description = "Outline for chest when it is empty",
			position = 5
	)
	default Color chestOutlineColorEmpty() { return new Color(255, 255, 0, 40); }

	// fill color for chest (empty)
	@Alpha
	@ConfigItem(
			keyName = "fillColorChestEmpty",
			name = "Fill Color Chest Empty",
			description = "Fill color for chest when it is empty",
			position = 6
	)
	default Color fillColorChestEmpty() { return new Color(255, 255, 0, 40); }

	// outline color for chest (full) -> rename, too long
	@Alpha
	@ConfigItem(
			keyName = "chestOutlineFull",
			name = "Chest Outline Full Color",
			description = "Outline for chest when it is full",
			position = 7
	)
	default Color chestOutlineColorFull() { return new Color(0, 128, 0 , 40); }

	// fill color for thest (full)
	@Alpha
	@ConfigItem(
			keyName = "fillColorChestFull",
			name = "Fill Color Chest Full",
			description = "Fill color for chest when it is full",
			position = 8
	)
	default Color fillColorChestFull() { return new Color(0, 128, 0, 40); }
}
