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
	default Color outlineColor() { return new Color(255, 0, 0, 200); }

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
	default Color fillColor() { return new Color(255, 0, 0, 102); }

	@Range(min = 0, max = 225)
	@ConfigItem(
			keyName = "fillColorOpacity",
			name = "Fill Color Opacity",
			description = "Sets opacity of fill color",
			position = 4
	)
	default int fillOpacity() { return 102; }

	// outline color for chest (empty) -> rename, too long
//	@Alpha
//	@ConfigItem(
//			keyName = "chestOutlineEmpty",
//			name = "Chest Outline (Empty)",
//			description = "Outline for chest when it is empty",
//			position = 5
//	)
//	default Color chestOutlineColorEmpty() { return new Color(255, 255, 0, 200); }
//
//	// fill color for chest (empty)
//	@Alpha
//	@ConfigItem(
//			keyName = "fillColorChestEmpty",
//			name = "Chest Fill (Empty)",
//			description = "Fill color for chest when it is empty",
//			position = 6
//	)
//	default Color fillColorChestEmpty() { return new Color(255, 255, 0, 102); }
//
//	// outline color for chest (full) -> rename, too long
//	@Alpha
//	@ConfigItem(
//			keyName = "chestOutlineFull",
//			name = "Chest Outline (Full)",
//			description = "Outline for chest when it is full",
//			position = 7
//	)
//	default Color chestOutlineColorFull() { return new Color(0, 255, 3, 200); }
//
//	// fill color for chest (full)
//	@Alpha
//	@ConfigItem(
//			keyName = "fillColorChestFull",
//			name = "Chest Fill (Full)",
//			description = "Fill color for chest when it is full",
//			position = 8
//	)
//	default Color fillColorChestFull() { return new Color(0, 255, 3, 102); }
}
