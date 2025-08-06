package tfar.cloudfreeze;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.math.Axis;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(CloudFreeze.MOD_ID)
public class CloudFreezeForge {

    public CloudFreezeForge() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        MinecraftForge.EVENT_BUS.addListener(this::clientCommand);
        // This method is invoked by the Forge mod loader when it is ready
        // to load your mod. You can access Forge and Common code in this
        // project.

        // Use Forge to bootstrap the Common mod.
        CloudFreeze.init();

    }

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

    void clientCommand(RegisterClientCommandsEvent event) {
        registerCommands(event.getDispatcher());
    }

    static void registerCommands(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("clouds")
                .then(Commands.literal("freeze")
                        .then(Commands.argument("stop", BoolArgumentType.bool())
                                .executes(CloudFreezeForge::freezeClouds)
                        )
                )
                .then(Commands.literal("seed")
                        .then(Commands.argument("value", DoubleArgumentType.doubleArg())
                                .executes(CloudFreezeForge::seedClouds)
                        )
                )
                .then(Commands.literal("randomize")
                        .executes(CloudFreezeForge::randomize)
                )
                .then(Commands.literal("rotate")
                        .executes(CloudFreezeForge::rotate)
                )
        );
    }

    static int freezeClouds(CommandContext<CommandSourceStack> ctx) {
        freeze = BoolArgumentType.getBool(ctx, "stop");
        return 1;
    }

    static int seedClouds(CommandContext<CommandSourceStack> ctx) {
        seed = DoubleArgumentType.getDouble(ctx, "value");
        return 1;
    }

    static int randomize(CommandContext<CommandSourceStack> ctx) {
        freeze = true;
        seed = 1000000000 * Math.random();
        CloudFreeze.LOG.info("Cloud Seed: {}", seed);
        return 1;
    }

    static int rotate(CommandContext<CommandSourceStack> ctx) {
        rotation+=90;
        return 1;
    }

}