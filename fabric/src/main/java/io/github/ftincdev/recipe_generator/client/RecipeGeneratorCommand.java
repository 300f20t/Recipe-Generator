package io.github.ftincdev.recipe_generator.client;

import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

public class RecipeGeneratorCommand {
    public static void addCommand() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
                CommonCommand.register(dispatcher, FabricClientCommandSource::sendFeedback)
        );
    }
}
