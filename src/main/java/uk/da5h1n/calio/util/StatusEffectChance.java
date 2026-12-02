package uk.da5h1n.calio.util;

import net.minecraft.world.effect.MobEffectInstance;

@Deprecated(forRemoval = true)
public record StatusEffectChance(MobEffectInstance statusEffectInstance, float chance) {

}
