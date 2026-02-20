package net.pixeldreamstudios.mobs_of_mythology.drakes.client;

import mod.azure.azurelib.common.api.client.model.GeoModel;
import net.minecraft.resources.ResourceLocation;
import net.pixeldreamstudios.mobs_of_mythology.drakes.MythDrakes;
import net.pixeldreamstudios.mobs_of_mythology.drakes.entity.DrakeEntity;

public class DrakeModel extends GeoModel<DrakeEntity> {

    @Override
    public ResourceLocation getModelResource(DrakeEntity object) {
        return ResourceLocation.fromNamespaceAndPath(
            MythDrakes.MOD_ID, "geo/entity/drake.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(DrakeEntity object) {
        return DrakeRenderer.LOCATION_BY_VARIANT.get(object.getVariant());
    }

    @Override
    public ResourceLocation getAnimationResource(DrakeEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(
            MythDrakes.MOD_ID, "animations/entity/drake.animation.json");
    }
}
