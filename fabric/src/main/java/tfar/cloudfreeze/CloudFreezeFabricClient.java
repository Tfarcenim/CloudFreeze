package tfar.cloudfreeze;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

public class CloudFreezeFabricClient implements ClientModInitializer {
    


    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((commandDispatcher, commandBuildContext) -> {
            registerCommands(commandDispatcher);
        });
    }

    void registerCommands(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(literal("clouds")
                .then(literal("freeze")
                        .then(argument("stop", BoolArgumentType.bool())
                                .executes(CloudFreezeFabricClient::freezeClouds)
                        )
                )
                .then(literal("seed")
                        .then(argument("value", DoubleArgumentType.doubleArg())
                                .executes(CloudFreezeFabricClient::seedClouds)
                        )
                )
                .then(literal("randomize")
                        .executes(CloudFreezeFabricClient::randomize)
                )
             //   .then(literal("rotate")
             //           .executes(CloudFreezeFabricClient::rotate)
            //    )
        );
    }

    public static LiteralArgumentBuilder<FabricClientCommandSource> literal(String name) {
        return LiteralArgumentBuilder.literal(name);
    }

    public static <T> RequiredArgumentBuilder<FabricClientCommandSource, T> argument(String name, ArgumentType<T> type) {
        return RequiredArgumentBuilder.argument(name, type);
    }


    static int freezeClouds(CommandContext<FabricClientCommandSource> ctx) {
        CloudFreeze.freeze = BoolArgumentType.getBool(ctx, "stop");
        return 1;
    }

    static int seedClouds(CommandContext<FabricClientCommandSource> ctx) {
        CloudFreeze.seed = FloatArgumentType.getFloat(ctx, "value");
        return 1;
    }

    static int randomize(CommandContext<FabricClientCommandSource> ctx) {
        CloudFreeze.freeze = true;
        CloudFreeze.seed = (float) (1000000000 * Math.random());
        CloudFreeze.LOG.info("Cloud Seed: {}", CloudFreeze.seed);
        return 1;
    }

    static int rotate(CommandContext<FabricClientCommandSource> ctx) {
        CloudFreeze.rotation+=90;
        return 1;
    }

}
