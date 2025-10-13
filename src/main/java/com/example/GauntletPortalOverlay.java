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
    // display kc on portal

    // chest does NOT have different id based on if its full or not
        // need to find if theres a way to detect if chest is full or not

    // on examine (full) 36087
    // on examine (empty) 36088

//    abex — 9/17/2021 2:09 PM
//    you can getId then getObjectComposition then check the imposter ids/ getImposter

//    @abex Thanks that worked. Calling client.getObjectDefinition(gameObject.getId()).getImpostor() get's me the ObjectComposition that is visible, and I can call ID on that.

    @Override
    public Dimension render(Graphics2D g)
    {
        GauntletPortalConfig c = plugin.getConfig();
        Set<GameObject> objs = plugin.getGauntletObjects();
        Set<GameObject> chestObj = plugin.getChestObject();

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

            if (c.fillOpacity() > 0) {
                g.fill(hull);
            }

            if (c.fillColor().getAlpha() > 0) {
                g.setColor(c.fillColor());
                g.fill(hull);
            }

            // Outline
            g.setColor(c.outlineColor());
            g.draw(hull);

        }

        // write logic for empty chest, then write logic for closed chest (might have different id's)

        for (GameObject chest : chestObj) {

            if (chest == null || chest.getConvexHull() == null)
                continue;

            Shape hull = chest.getConvexHull();

//            if (c.fillColorChestEmpty().getAlpha() > 0)
//            {
//                g.setColor(c.fillColorChestEmpty());
//                g.fill(hull);
//            }

            // Outline
//            g.setColor(c.chestOutlineColorEmpty());
            g.draw(hull);

        }

        // test123

        return null;
    }
}
