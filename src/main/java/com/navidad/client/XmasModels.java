package com.navidad.client;

import com.navidad.NavidadMod;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;

/** Gorro de Santa, barba y bufanda (cubos que se pegan a la cabeza o al cuerpo del mob). */
public final class XmasModels {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(NavidadMod.MOD_ID, "xmas"), "main");
    public static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(NavidadMod.MOD_ID, "textures/entity/xmas.png");

    public static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        // textura: rojo (y 0-24), blanco peludo (y 24-40), rayas rojo/blanco (y 40-52)
        root.addOrReplaceChild("hat", CubeListBuilder.create()
                .texOffs(0, 24).addBox(-4.5F, -9.0F, -4.5F, 9.0F, 2.0F, 9.0F)
                .texOffs(0, 0).addBox(-3.5F, -12.0F, -3.5F, 7.0F, 3.0F, 7.0F)
                .texOffs(0, 0).addBox(-2.5F, -14.5F, -2.0F, 5.0F, 3.0F, 5.0F)
                .texOffs(0, 0).addBox(-1.5F, -16.5F, -0.5F, 3.0F, 3.0F, 3.0F)
                .texOffs(0, 24).addBox(-1.5F, -15.0F, 2.5F, 3.0F, 3.0F, 3.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("beard", CubeListBuilder.create()
                .texOffs(0, 24).addBox(-4.0F, -2.5F, -4.8F, 8.0F, 3.0F, 2.0F)
                .texOffs(0, 24).addBox(-2.5F, 0.5F, -4.8F, 5.0F, 4.0F, 2.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("scarf", CubeListBuilder.create()
                .texOffs(0, 40).addBox(-4.5F, -0.5F, -2.5F, 9.0F, 3.0F, 5.0F)
                .texOffs(0, 40).addBox(0.5F, 2.5F, -3.1F, 2.0F, 6.0F, 1.0F),
                PartPose.ZERO);
        return LayerDefinition.create(mesh, 64, 64);
    }

    private XmasModels() {
    }
}
