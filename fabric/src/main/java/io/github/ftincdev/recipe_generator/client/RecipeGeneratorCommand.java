package io.github.ftincdev.recipe_generator.client;

import io.github.ftincdev.recipe_generator.CommonClass;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.network.chat.Component;

public class RecipeGeneratorCommand {
	// TODO: localization
	public static void addCommand() {
		ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> dispatcher.register(ClientCommandManager.literal("rgui")
                .executes(context -> {
                    if (CommonClass.isUIHidden) {
                        context.getSource().sendFeedback(Component.literal("The Recipe Generator GUI is shown"));
                        CommonClass.isUIHidden = false;
                    } else {
                        context.getSource().sendFeedback(Component.literal("The Recipe Generator GUI is hidden"));
                        CommonClass.isUIHidden = true;
                    }
                    return 1;
                })
                .then(ClientCommandManager.literal("addRecipe")
                        .executes(context -> {
                            // TODO: action
                            context.getSource().sendFeedback(Component.literal("The Recipe Generator GUI in addRecipe mode"));
                            return 1;
                        })
                )
                .then(ClientCommandManager.literal("remove")
                        .executes(context -> {
                            // TODO: action
                            context.getSource().sendFeedback(Component.literal("The Recipe Generator GUI remove mode"));
                            return 1;
                        })
                )
        ));
	}
}
