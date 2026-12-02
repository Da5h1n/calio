package uk.da5h1n.calio.util;

import com.mojang.serialization.DynamicOps;
import uk.da5h1n.calio.CalioServer;
import uk.da5h1n.calio.mixin.CachedRegistryInfoGetterAccessor;
import uk.da5h1n.calio.mixin.RegistryOpsAccessor;
import java.util.Optional;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;

public class RegistryOpsUtil {

	public static <I> Optional<RegistryOps<I>> getOrCreate(DynamicOps<I> ops) {

		if (ops instanceof RegistryOps<I> regOps) {
			return Optional.of(regOps);
		}

		else {
			return CalioServer.getDynamicRegistries().map(drm -> drm.createSerializationContext(ops));
		}

	}

	public static <I> Optional<HolderLookup.Provider> getWrapperLookup(DynamicOps<I> ops) {
		return CalioServer.getDynamicRegistries()
			.map(HolderLookup.Provider.class::cast)
			.or(() -> {

				RegistryOps.RegistryInfoLookup infoGetter = getOrCreate(ops)
					.map(RegistryOpsAccessor.class::cast)
					.map(RegistryOpsAccessor::getLookupProvider)
					.orElse(null);

				return infoGetter instanceof CachedRegistryInfoGetterAccessor cachedInfoGetter
					? Optional.of(cachedInfoGetter.getLookupProvider())
					: Optional.empty();

			});
	}

	public static <T, I> Optional<HolderGetter<T>> getEntryLookup(DynamicOps<I> ops, ResourceKey<? extends Registry<T>> registryRef) {
		return CalioServer.getDynamicRegistries()
			.flatMap(registries -> registries.lookup(registryRef))
			.map(impl -> (HolderGetter<T>) impl)
			.or(() -> getOrCreate(ops)
				.flatMap(registryOps -> registryOps.getter(registryRef)));
	}

}
