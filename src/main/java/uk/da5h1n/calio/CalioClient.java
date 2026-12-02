package uk.da5h1n.calio;

import uk.da5h1n.calio.network.CalioNetworkingClient;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public class CalioClient implements ClientModInitializer {

    @Override
    @Environment(EnvType.CLIENT)
    public void onInitializeClient() {
        CalioNetworkingClient.registerReceivers();
    }
}
