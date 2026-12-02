package uk.da5h1n.calio.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;

@Mixin(HolderSet.ListBacked.class)
public interface RegistryEntryListBackedAccessor<E> {

	@Invoker
	List<Holder<E>> callContents();

}
