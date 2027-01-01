package com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.general;

import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;


public class MiniRenderLayerInfo extends RenderLayerInfo {
    public MiniRenderLayerInfo(String rider, String model) {
        super(rider, model);
    }

    public float getScaleX() {
        return 0.5f;
    }

    public float getScaleY() {
        return 0.5f;
    }

    public float getScaleZ() {
        return 0.5f;
    }
}