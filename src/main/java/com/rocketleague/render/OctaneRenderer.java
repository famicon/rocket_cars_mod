package com.rocketleague.render;

import com.rocketleague.RocketLeagueMod;
import com.rocketleague.entities.RocketCarEntity;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

/** Placeholder renderer (draws no model yet). Swap in a real model later. */
public class OctaneRenderer extends EntityRenderer<RocketCarEntity> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(RocketLeagueMod.MOD_ID, "textures/entity/octane.png");

    public OctaneRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(RocketCarEntity entity) {
        return TEXTURE;
    }
}
