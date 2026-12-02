package com.netless.app.transport

/**
 * Every protocol available in the local examples/ tree.
 *
 * [source] points at the repository that actually implements the core. A core
 * is linked into the app as an adapter; the catalog itself carries no network
 * code so that profiles and UI stay independent of a particular implementation.
 */
enum class TransportFamily {
    TURN_CALL,
    WEBRTC,
    WEBDAV,
    DNS_TUNNEL,
    GO_TUNNEL,
    NETSTACK,
    HTTP_IMPERSONATION,
}

enum class CoreLanguage(val label: String) {
    RUST("Rust"),
    GO("Go"),
    KOTLIN("Kotlin"),
    JAVA("Java"),
    SWIFT("Swift"),
    MULTI("multi"),
}

enum class CoreStatus(val label: String) {
    AVAILABLE("available"),
    NEEDS_NATIVE_BUILD("needs native build"),
    EXTERNAL("external core"),
}

data class TransportDescriptor(
    val id: String,
    val name: String,
    val family: TransportFamily,
    val language: CoreLanguage,
    val status: CoreStatus,
    val source: String,
    val summary: String,
    val supportsServerDeploy: Boolean,
    val scheme: String? = null,
)

object TransportCatalog {
    val all: List<TransportDescriptor> = listOf(
        TransportDescriptor(
            id = "mrtt",
            name = "MRTT",
            family = TransportFamily.TURN_CALL,
            language = CoreLanguage.RUST,
            status = CoreStatus.NEEDS_NATIVE_BUILD,
            source = "examples/MRTT",
            summary = "Tunnel through VK, MAX and Jitsi call TURN relays",
            supportsServerDeploy = true,
        ),
        TransportDescriptor(
            id = "csqtt",
            name = "CSQTT",
            family = TransportFamily.TURN_CALL,
            language = CoreLanguage.RUST,
            status = CoreStatus.NEEDS_NATIVE_BUILD,
            source = "examples/csqtt",
            summary = "Raw IP packets over VK call TURN/RTP relays",
            supportsServerDeploy = true,
            scheme = "csqtt://",
        ),
        TransportDescriptor(
            id = "qwdtt",
            name = "qWDTT",
            family = TransportFamily.TURN_CALL,
            language = CoreLanguage.GO,
            status = CoreStatus.NEEDS_NATIVE_BUILD,
            source = "examples/proxy-turn-vk-android",
            summary = "WireGuard over VK call TURN relay",
            supportsServerDeploy = true,
        ),
        TransportDescriptor(
            id = "openflux",
            name = "OpenFlux",
            family = TransportFamily.GO_TUNNEL,
            language = CoreLanguage.GO,
            status = CoreStatus.NEEDS_NATIVE_BUILD,
            source = "examples/OpenFlux",
            summary = "IPv4 TCP/UDP tunnel with pluggable signed JS transports",
            supportsServerDeploy = true,
        ),
        TransportDescriptor(
            id = "openflux-android",
            name = "OpenFlux Android",
            family = TransportFamily.GO_TUNNEL,
            language = CoreLanguage.KOTLIN,
            status = CoreStatus.NEEDS_NATIVE_BUILD,
            source = "examples/OpenFluxAndroid",
            summary = "Compose client for OpenFlux with captcha browser",
            supportsServerDeploy = false,
        ),
        TransportDescriptor(
            id = "rawline",
            name = "Rawline Mobile",
            family = TransportFamily.GO_TUNNEL,
            language = CoreLanguage.GO,
            status = CoreStatus.NEEDS_NATIVE_BUILD,
            source = "examples/RawlineMobile",
            summary = "sing-box / Xray client with many protocol profiles",
            supportsServerDeploy = false,
        ),
        TransportDescriptor(
            id = "wireturn",
            name = "WireTurn",
            family = TransportFamily.WEBRTC,
            language = CoreLanguage.KOTLIN,
            status = CoreStatus.NEEDS_NATIVE_BUILD,
            source = "examples/WireTurn",
            summary = "WebRTC and WebDAV tunnels: Turnable, olcRTC, FreeTurn",
            supportsServerDeploy = false,
        ),
        TransportDescriptor(
            id = "olcrtc",
            name = "olcRTC",
            family = TransportFamily.WEBRTC,
            language = CoreLanguage.GO,
            status = CoreStatus.NEEDS_NATIVE_BUILD,
            source = "examples/olcrtc",
            summary = "Tunnel through video conference platforms",
            supportsServerDeploy = true,
        ),
        TransportDescriptor(
            id = "olcbox",
            name = "olcbox",
            family = TransportFamily.WEBRTC,
            language = CoreLanguage.KOTLIN,
            status = CoreStatus.NEEDS_NATIVE_BUILD,
            source = "examples/olcbox",
            summary = "Kotlin Multiplatform UI around olcRTC",
            supportsServerDeploy = false,
        ),
        TransportDescriptor(
            id = "webrtc-rs",
            name = "webrtc.rs",
            family = TransportFamily.WEBRTC,
            language = CoreLanguage.RUST,
            status = CoreStatus.NEEDS_NATIVE_BUILD,
            source = "examples/webrtc",
            summary = "Async WebRTC implementation used by Rust cores",
            supportsServerDeploy = false,
        ),
        TransportDescriptor(
            id = "netstack-smoltcp",
            name = "netstack-smoltcp",
            family = TransportFamily.NETSTACK,
            language = CoreLanguage.RUST,
            status = CoreStatus.NEEDS_NATIVE_BUILD,
            source = "examples/netstack-smoltcp",
            summary = "TUN packets to TCP streams and UDP datagrams",
            supportsServerDeploy = false,
        ),
        TransportDescriptor(
            id = "primp",
            name = "primp",
            family = TransportFamily.HTTP_IMPERSONATION,
            language = CoreLanguage.RUST,
            status = CoreStatus.NEEDS_NATIVE_BUILD,
            source = "examples/primp",
            summary = "HTTP client that impersonates browsers",
            supportsServerDeploy = false,
        ),
    )

    fun byId(id: String): TransportDescriptor? = all.firstOrNull { it.id == id }

    fun byFamily(family: TransportFamily): List<TransportDescriptor> =
        all.filter { it.family == family }

    fun matching(query: String): List<TransportDescriptor> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return all
        return all.filter {
            it.name.lowercase().contains(q) ||
                it.summary.lowercase().contains(q) ||
                it.family.name.lowercase().contains(q)
        }
    }
}
