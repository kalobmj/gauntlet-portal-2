package com.example;

import javax.inject.Inject;
import java.awt.*;
import java.util.Set;

import lombok.extern.slf4j.Slf4j;
import net.runelite.api.GameObject;
import net.runelite.api.Client;
import net.runelite.client.ui.overlay.*;

@Slf4j
public class GauntletPortalOverlay extends Overlay
{
    private final Client client;
    private final GauntletPortalConfig config;
    private final GauntletPortalPlugin plugin;

    @Inject
    private GauntletPortalOverlay(Client client,
                                  GauntletPortalConfig config,
                                  GauntletPortalPlugin plugin)
    {
        setPosition(OverlayPosition.DYNAMIC);
        setLayer(OverlayLayer.ABOVE_SCENE);
        setPriority(OverlayPriority.HIGH);
        this.client = client;
        this.config = config;
        this.plugin = plugin;
    }

    // then we will:
    // grab portal object
    // outline it
    // fill it in (optional)
    // get kc (call kc api) (might have to update manually)
        // - > possibly develop a function to get the api kill count, count when use kills hunleef, then manually update kc (kc api can be slow to update)
            // -> try to reference other plugin if possible
    // display kc on portal
    // be able to customize or pick from dropdown menu font type (comic sans)
    // possibly have 2 different options for chest
        // options for full / empty chest

    @Override
    public Dimension render(Graphics2D g)
    {
        GauntletPortalConfig c = plugin.getConfig();
        Set<GameObject> objs = plugin.getGauntletObjects();

        if (objs.isEmpty()) { return null; }

        // Nice crisp lines:
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // outline width
        BasicStroke stroke = new BasicStroke(c.strokeWidth());
        g.setStroke(stroke);

        for (GameObject obj : objs)
        {
            if (obj == null || obj.getConvexHull() == null)
                continue;

            Shape hull = obj.getConvexHull();

            // logic for filling in will go here

            if (c.fillColor().getAlpha() > 0) {
                g.setColor(c.fillColor());
                g.fill(hull);
            }

            // Outline
            g.setColor(c.outlineColor());
            g.draw(hull);

            // you will need to split up coloring by each item (figure out graphics)

            // have config variables for : portal color, chest color
            // both colors will have opacity settings
            // have config variables for fill colors
            //  will have opacity settings
        }
        return null;
    }
}
