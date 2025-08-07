package tfar.cloudfreeze;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// This class is part of the common project meaning it is shared between all supported loaders. Code written here can only
// import and access the vanilla codebase, libraries used by vanilla, and optionally third party libraries that provide
// common compatible binaries. This means common code can not directly use loader specific concepts such as Forge events
// however it will be compatible with all supported mod loaders.
public class CloudFreeze {

    public static final String MOD_ID = "cloudfreeze";
    public static final String MOD_NAME = "CloudFreeze";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_NAME);
    static boolean freeze;
    static double seed;
    static float rotation;

    public static double cloudSeed(double original) {
        if (freeze) {
            return seed;
        }
        return original;
    }

    public static void rotateClouds(PoseStack poseStack) {
        poseStack.mulPose(Axis.YP.rotationDegrees(rotation));
    }
}