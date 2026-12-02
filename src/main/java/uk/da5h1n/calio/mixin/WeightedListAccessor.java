package uk.da5h1n.calio.mixin;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;
import net.minecraft.world.entity.ai.behavior.ShufflingList;

@Mixin(ShufflingList.class)
public interface WeightedListAccessor<E> {

    @Final
    @Accessor
    List<ShufflingList.WeightedEntry<E>> getEntries();

}
