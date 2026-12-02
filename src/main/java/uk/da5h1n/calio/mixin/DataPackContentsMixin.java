package uk.da5h1n.calio.mixin;

import uk.da5h1n.calio.CalioServer;
import java.util.List;
import net.minecraft.commands.Commands;
import net.minecraft.core.Registry;
import net.minecraft.server.ReloadableServerRegistries;
import net.minecraft.server.ReloadableServerResources;
import net.minecraft.server.permissions.PermissionSet;
import net.minecraft.util.Unit;
import net.minecraft.world.flag.FeatureFlagSet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ReloadableServerResources.class)
public abstract class DataPackContentsMixin {

    @Inject(method = "<init>", at = @At("RETURN"))
    private void calio$cacheDynamicRegistries(
            ReloadableServerRegistries.LoadResult loadResult,
            FeatureFlagSet enabledFeatures,
            Commands.CommandSelection commandSelection,
            List<Registry.PendingTags<?>> postponedTags,
            PermissionSet functionCompilationPermissions,
            List<?> pendingComponents,
            CallbackInfo ci
    ) {
        CalioServer.DYNAMIC_REGISTRIES.put(Unit.INSTANCE, loadResult.layers().compositeAccess());
        CalioServer.DATA_PACK_CONTENTS.put(Unit.INSTANCE, (ReloadableServerResources) (Object) this);
    }

}