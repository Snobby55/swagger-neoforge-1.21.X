package net.snobby55.swaggermod.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.level.Level;

public class ModFoodProperties {
    public static final FoodProperties GLOGNUT = new FoodProperties.Builder()
            .nutrition(3)
            .saturationModifier(0.25f)
            .alwaysEdible()
            .fast()
            .effect(() -> new MobEffectInstance(MobEffects.JUMP, 400, 10), 0.35f)

            .build();

}
