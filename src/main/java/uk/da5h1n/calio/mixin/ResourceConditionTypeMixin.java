package uk.da5h1n.calio.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import uk.da5h1n.calio.util.CalioResourceConditions;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditionType;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ResourceConditionType.class)
public interface ResourceConditionTypeMixin {

    @ModifyExpressionValue(method = "/lambda\\$static\\$\\d+/", at = @At(value = "INVOKE", target = "Lnet/fabricmc/fabric/api/resource/conditions/v1/ResourceConditions;getConditionType(Lnet/minecraft/resources/Identifier;)Lnet/fabricmc/fabric/api/resource/conditions/v1/ResourceConditionType;"))
    private static ResourceConditionType<?> calio$applyAliases(ResourceConditionType<?> original, Identifier id) {
        return original != null
                ? original
                : ResourceConditions.getConditionType(CalioResourceConditions.ALIASES.resolveAlias(id, k -> ResourceConditions.getConditionType(k) != null));
    }

}
