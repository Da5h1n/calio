package uk.da5h1n.calio.mixin;

import net.minecraft.core.HolderLookup;
import net.minecraft.resources.RegistryOps;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(RegistryOps.HolderLookupAdapter.class)
public interface CachedRegistryInfoGetterAccessor {

    @Final
    @Accessor
    HolderLookup.Provider getLookupProvider();

}
