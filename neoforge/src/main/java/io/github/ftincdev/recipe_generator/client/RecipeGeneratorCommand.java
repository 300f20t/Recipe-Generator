package io.github.ftincdev.recipe_generator.client;

import net.minecraft.commands.CommandSourceStack;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;

public class RecipeGeneratorCommand {
    public static void addCommand(RegisterClientCommandsEvent event) {
        CommonCommand.register(event.getDispatcher(), CommandSourceStack::sendSystemMessage);
    }
}
