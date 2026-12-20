package io.github.ftincdev.recipe_generator.client;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.github.ftincdev.recipe_generator.CommonClass;
import net.minecraft.network.chat.Component;
import java.util.function.BiConsumer;

public class CommonCommand {
    public static <S> void register(CommandDispatcher<S> dispatcher, BiConsumer<S, Component> feedbackSender) {
        dispatcher.register(LiteralArgumentBuilder.<S>literal("rgui")
                .executes(ctx -> {
                    if (CommonClass.isUIHidden) {
                        feedbackSender.accept(ctx.getSource(), Component.translatable("recipe_generator.message.shown"));
                        CommonClass.isUIHidden = false;
                    } else {
                        feedbackSender.accept(ctx.getSource(), Component.translatable("recipe_generator.message.hidden"));
                        CommonClass.isUIHidden = true;
                    }
                    return 1;
                })
                .then(LiteralArgumentBuilder.<S>literal("addRecipe")
                        .executes(ctx -> {
                            // TODO: action
                            feedbackSender.accept(ctx.getSource(), Component.translatable("recipe_generator.message.add_recipe"));
                            return 1;
                        })
                )
                .then(LiteralArgumentBuilder.<S>literal("remove")
                        .executes(ctx -> {
                            // TODO: action
                            feedbackSender.accept(ctx.getSource(), Component.translatable("recipe_generator.message.remove"));
                            return 1;
                        })
                )
        );
    }
}
