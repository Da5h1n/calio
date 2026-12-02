package uk.da5h1n.calio.resource.condition;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import uk.da5h1n.calio.util.CalioResourceConditions;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditionType;
import net.minecraft.resources.RegistryOps;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public record AllNamespacesLoadedResourceCondition(List<String> namespaces) implements ResourceCondition {

    public static final MapCodec<AllNamespacesLoadedResourceCondition> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
        Codec.STRING.listOf().fieldOf("namespaces").forGetter(AllNamespacesLoadedResourceCondition::namespaces)
    ).apply(instance, AllNamespacesLoadedResourceCondition::new));

    @Override
    public ResourceConditionType<?> getType() {
        return CalioResourceConditions.ALL_NAMESPACES_LOADED;
    }

    @Override
    public boolean test(@Nullable RegistryOps.RegistryInfoLookup registryInfo) {
        return CalioResourceConditions.namespacesLoaded(namespaces, true);
    }

}
