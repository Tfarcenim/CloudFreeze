package tfar.cloudfreeze.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.CloudRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tfar.cloudfreeze.CloudFreeze;

@Mixin(CloudRenderer.class)
@Debug(export = true)
public class LevelRendererMixin {

    @ModifyVariable(method = "render",ordinal = 1, at = @At(value = "HEAD"))
    private float freezeClouds(float original) {
        return CloudFreeze.cloudSeed(original);
    }

  //  @Inject(method = "renderClouds",at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V"))
  //  private void rotateClouds(PoseStack poseStack, Matrix4f projectionMatrix, float partialTick, double camX, double camY, double camZ, CallbackInfo ci) {
  //      CloudFreeze.rotateClouds(poseStack);
  //  }
}
