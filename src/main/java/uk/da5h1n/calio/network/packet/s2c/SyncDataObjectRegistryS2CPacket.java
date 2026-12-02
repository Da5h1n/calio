package uk.da5h1n.calio.network.packet.s2c;

import uk.da5h1n.calio.Calio;
import uk.da5h1n.calio.registry.DataObjectRegistry;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record SyncDataObjectRegistryS2CPacket(DataObjectRegistry<?> registry) implements CustomPacketPayload {

    public static final Type<SyncDataObjectRegistryS2CPacket> PACKET_ID = new Type<>(Calio.identifier("s2c/sync_data_object_registry"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SyncDataObjectRegistryS2CPacket> PACKET_CODEC = StreamCodec.ofMember(SyncDataObjectRegistryS2CPacket::write, SyncDataObjectRegistryS2CPacket::read);

    public static SyncDataObjectRegistryS2CPacket read(RegistryFriendlyByteBuf buf) {

        Identifier registryId = buf.readIdentifier();
        DataObjectRegistry<?> registry = DataObjectRegistry.getRegistry(registryId);

        return new SyncDataObjectRegistryS2CPacket(registry.receive(buf));

    }

    public void write(RegistryFriendlyByteBuf buf) {
        buf.writeIdentifier(registry.getRegistryId());
        registry.send(buf);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return PACKET_ID;
    }

}
