package uk.da5h1n.calio;

import com.mojang.serialization.DataResult;
import uk.da5h1n.calio.network.packet.s2c.SyncDataObjectRegistryS2CPacket;
import uk.da5h1n.calio.registry.DataObjectRegistry;
import uk.da5h1n.calio.util.CalioResourceConditions;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.advancements.triggers.CriterionTrigger;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Unit;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.ApiStatus;

import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class Calio implements ModInitializer {

	public static final Logger LOGGER = LogManager.getLogger(Calio.class);
	public static final String MOD_NAMESPACE = "calio";

	/**
	 * Only to be used in {@link CalioResourceConditions}
	 */
	@ApiStatus.Internal
	public static final Map<Unit, Collection<String>> LOADED_NAMESPACES = new ConcurrentHashMap<>();

	@Override
	public void onInitialize() {

		Registry.register((Registry<CriterionTrigger<CodeTriggerCriterion.Conditions>>) (Registry<?>) BuiltInRegistries.TRIGGER_TYPES, CodeTriggerCriterion.ID, CodeTriggerCriterion.INSTANCE);
		CalioResourceConditions.register();

		PayloadTypeRegistry.clientboundPlay().register(SyncDataObjectRegistryS2CPacket.PACKET_ID, SyncDataObjectRegistryS2CPacket.PACKET_CODEC);
		ServerLifecycleEvents.SYNC_DATA_PACK_CONTENTS.register((player, joined) -> DataObjectRegistry.performAutoSync(player));

	}

	public static Identifier identifier(String path) {
		return Identifier.fromNamespaceAndPath(MOD_NAMESPACE, path);
	}

	/**
	 * <b>Use {@link TagKey#equals(Object)} (or {@link Objects#equals(Object, Object)} if nullability is of concern) instead.</b>
	 */
	@Deprecated(forRemoval = true)
	public static <T> boolean areTagsEqual(ResourceKey<? extends Registry<T>> registryKey, TagKey<T> tag1, TagKey<T> tag2) {
		return areTagsEqual(tag1, tag2);
	}

	/**
	 * <b>Use {@link TagKey#equals(Object)} (or {@link Objects#equals(Object, Object)} if nullability is of concern) instead.</b>
	 */
	@Deprecated(forRemoval = true)
	public static <T> boolean areTagsEqual(TagKey<T> tag1, TagKey<T> tag2) {
		return tag1 == tag2
				|| tag1 != null
				&& tag2 != null
				&& tag1.registry().equals(tag2.registry())
				&& tag1.location().equals(tag2.location());
	}

	public static <R> DataResult<R> createMissingRequiredFieldError(String name) {
		return DataResult.error(() -> "Required field \"" + name + "\" is missing!");
	}

}
