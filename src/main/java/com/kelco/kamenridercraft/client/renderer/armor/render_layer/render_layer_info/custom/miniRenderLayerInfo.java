package com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom;

import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;


public class miniRenderLayerInfo extends RenderLayerInfo {
    public miniRenderLayerInfo(String rider,String model) {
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

    public float getX() {
        return 0f;
    }

    public float getY() {
        return 00f;
    }

    public float getZ() {
        return 0f;
    }


}