package uk.da5h1n.calio.data;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;

public abstract class ExtendedSinglePreparationResourceReloader<T> implements PreparableReloadListener {

    @Override
    public final CompletableFuture<Void> reload(SharedState currentReload, Executor taskExecutor, PreparationBarrier preparationBarrier, Executor reloadExecutor) {
        ResourceManager manager = currentReload.resourceManager();
        return CompletableFuture.supplyAsync(() -> this.prepare(manager, Profiler.get()), taskExecutor)
                .thenCompose(preparationBarrier::wait)
                .thenAcceptAsync(prepared -> this.processBeforeApply(prepared, manager, Profiler.get()), reloadExecutor);
    }

    protected abstract T prepare(ResourceManager manager, ProfilerFiller profiler);

    protected abstract void apply(T prepared, ResourceManager manager, ProfilerFiller profiler);

    protected final void processBeforeApply(T prepared, ResourceManager manager, ProfilerFiller profiler) {
        this.preApply(prepared, manager, profiler);
        this.apply(prepared, manager, profiler);
    }

    protected void preApply(T prepared, ResourceManager manager, ProfilerFiller profiler) {

    }

}