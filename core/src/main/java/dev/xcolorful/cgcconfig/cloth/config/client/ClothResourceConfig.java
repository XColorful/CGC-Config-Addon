package dev.xcolorful.cgcconfig.cloth.config.client;

import dev.xcolorful.customgun.client.config.ResourceConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.network.chat.Component;

public class ClothResourceConfig {

    public static void init(ConfigBuilder builder, ConfigEntryBuilder entryBuilder) {
        ConfigCategory resourceConfig = builder.getOrCreateCategory(Component.translatable("config.cgcconfig.resource"));

        resourceConfig.addEntry(
                entryBuilder.startBooleanToggle(Component.translatable("config.cgcconfig.resource.ignore_vanilla_pack_compatibility"), ResourceConfig.IGNORE_VANILLA_PACK_COMPATIBILITY.get())
                        .setTooltip(Component.translatable("config.cgcconfig.resource.ignore_vanilla_pack_compatibility.desc"))
                        .setDefaultValue(true)
                        .setSaveConsumer(newValue -> ResourceConfig.IGNORE_VANILLA_PACK_COMPATIBILITY.set(newValue))
                        .build()
        );
    }
}
