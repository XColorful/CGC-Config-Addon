package dev.xcolorful.cgcconfig.cloth.config.client;

import dev.xcolorful.customgun.client.config.TrainerConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.network.chat.Component;

public class ClothTrainerConfig {

    public static void init(ConfigBuilder builder, ConfigEntryBuilder entryBuilder) {
        ConfigCategory trainerConfig = builder.getOrCreateCategory(Component.translatable("config.cgcconfig.trainer"));

        trainerConfig.addEntry(
                entryBuilder.startBooleanToggle(Component.translatable("config.cgcconfig.trainer.enable_zeroing_zone"), TrainerConfig.ENABLE_ZEROING_ZONE.get())
                        .setTooltip(Component.translatable("config.cgcconfig.trainer.enable_zeroing_zone.desc"))
                        .setDefaultValue(true)
                        .setSaveConsumer(newValue -> TrainerConfig.ENABLE_ZEROING_ZONE.set(newValue))
                        .build()
        );
        trainerConfig.addEntry(
                entryBuilder.startBooleanToggle(Component.translatable("config.cgcconfig.trainer.sphere_zeroing_zone"), TrainerConfig.SPHERE_ZEROING_ZONE.get())
                        .setTooltip(Component.translatable("config.cgcconfig.trainer.sphere_zeroing_zone.desc"))
                        .setDefaultValue(false)
                        .setSaveConsumer(newValue -> TrainerConfig.SPHERE_ZEROING_ZONE.set(newValue))
                        .build()
        );
        trainerConfig.addEntry(
                entryBuilder.startDoubleField(Component.translatable("config.cgcconfig.trainer.zeroing_zone_transparency"), TrainerConfig.ZEROING_ZONE_TRANSPARENCY.get())
                        .setTooltip(Component.translatable("config.cgcconfig.trainer.zeroing_zone_transparency.desc"))
                        .setDefaultValue(0.25).setMin(0.0).setMax(1.0)
                        .setSaveConsumer(newValue -> TrainerConfig.ZEROING_ZONE_TRANSPARENCY.set(newValue))
                        .build()
        );
    }
}
