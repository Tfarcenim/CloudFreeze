package tfar.cloudfreeze.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.LevelRenderer;
import org.checkerframework.checker.units.qual.A;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tfar.cloudfreeze.CloudFreezeForge;

@Mixin(LevelRenderer.class)
@Debug(export = true)
public class LevelRendererMixin {

    @ModifyVariable(method = "renderClouds",ordinal = 4, at = @At(value = "STORE", ordinal = 0))
    private double freezeClouds(double original) {
        return CloudFreezeForge.cloudSeed(original);
    }

    @Inject(method = "renderClouds",at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V"))
    private void rotateClouds(PoseStack poseStack, Matrix4f projectionMatrix, float partialTick, double camX, double camY, double camZ, CallbackInfo ci) {
        CloudFreezeForge.rotateClouds(poseStack);
    }
}
