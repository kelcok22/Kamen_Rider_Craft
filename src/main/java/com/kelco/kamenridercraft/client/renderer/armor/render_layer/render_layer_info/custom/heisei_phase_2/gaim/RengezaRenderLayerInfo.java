package com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_2.gaim;

import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;


public class RengezaRenderLayerInfo extends RenderLayerInfo {
    public RengezaRenderLayerInfo() {
        super("part/rengeza", "part/rengeza", "part/rengeza_glowmask");
    }

    public float getScaleX() {
        return 2f;
    }

    public float getScaleY() {
        return 2f;
    }

    public float getScaleZ() {
        return 2f;
    }

    public float getY() {
        return -0.3f;
    }
}