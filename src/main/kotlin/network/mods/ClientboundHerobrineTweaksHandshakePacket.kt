package fr.herobrine.network.mods

import fr.herobrine.network.AbstractPacket
import fr.herobrine.network.PacketInfo
import fr.herobrine.util.identifier
import net.minecraft.network.codec.StreamCodec

/**
 * Packet envoyé à **Herobrine Tweaks** en réponse à [ServerboundHerobrineTweaksHandshakePacket],
 * afin de lui confirmer que le serveur prend en charge le mod.
 */
object ClientboundHerobrineTweaksHandshakePacket: AbstractPacket() {
    override fun packetInfo() = PACKET_INFO

    @JvmField
    val PACKET_INFO = PacketInfo(
        identifier = identifier("herobrine:hbtweaks/handshake_response"),
        streamCodec = StreamCodec.unit(ClientboundHerobrineTweaksHandshakePacket)
    )
}
