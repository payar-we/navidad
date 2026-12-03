package com.navidad.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;

public class XmasLayer<T extends LivingEntity, M extends EntityModel<T>> extends RenderLayer<T, M> {
    public enum Kind { ZOMBIE, SKELETON, CREEPER }

    private final ModelPart hat;
    private final ModelPart beard;
    private final ModelPart scarf;
    private final Kind kind;

    public XmasLayer(RenderLayerParent<T, M> parent, ModelPart root, Kind kind) {
        super(parent);
        this.hat = root.getChild("hat");
        this.beard = root.getChild("beard");
        this.scarf = root.getChild("scarf");
        this.kind = kind;
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T entity,
                       float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        if (entity.isInvisible()) {
            return;
        }
        M model = getParentModel();
        ModelPart head = part(model, "head");
        ModelPart body = part(model, "body");
        VertexConsumer vc = buffer.getBuffer(RenderType.entityCutoutNoCull(XmasModels.TEXTURE));
        int overlay = LivingEntityRenderer.getOverlayCoords(entity, 0.0F);

        if (head != null) {
            poseStack.pushPose();
            head.translateAndRotate(poseStack);
            hat.render(poseStack, vc, packedLight, overlay);
            if (kind == Kind.ZOMBIE) {
                beard.render(poseStack, vc, packedLight, overlay);
            }
            poseStack.popPose();
        }
        if (body != null && kind != Kind.SKELETON) {
            poseStack.pushPose();
            body.translateAndRotate(poseStack);
            scarf.render(poseStack, vc, packedLight, overlay);
            poseStack.popPose();
        }
    }

    private static ModelPart part(EntityModel<?> model, String name) {
        if (model instanceof HumanoidModel<?> humanoid) {
            return name.equals("head") ? humanoid.head : humanoid.body;
        }
        if (model instanceof HierarchicalModel<?> hierarchical) {
            return hierarchical.root().getChild(name);
        }
        return null;
    }
}
