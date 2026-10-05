package com.kizzyjune.gamecorruptor9000.Mixin;

import com.kizzyjune.gamecorruptor9000.EarlyConfig;
import com.kizzyjune.gamecorruptor9000.StringUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.contents.PlainTextContents;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(Component.class)
interface ComponentMixin {
    /**
     * @author kizzy-june
     * @reason Randomise characters in literal component calls
     */
    @Overwrite
    static MutableComponent literal(String in) {
        return Boolean.parseBoolean(EarlyConfig.read("corruptText")) ? MutableComponent.create(PlainTextContents.create(StringUtils.randomise(in))) : MutableComponent.create(PlainTextContents.create(in));
    }
    /**
     * @author kizzy-june
     * @reason Randomise characters in translation key component calls
     */
    @Overwrite
    static MutableComponent translatable(String in) {
       return Boolean.parseBoolean(EarlyConfig.read("corruptText")) ? MutableComponent.create(PlainTextContents.create(StringUtils.randomise(in))) : MutableComponent.create(new TranslatableContents(in, null, TranslatableContents.NO_ARGS));
    }
}