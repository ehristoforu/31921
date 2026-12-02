package com.netless.app.core

import com.netless.app.data.Profile

/** Runtime side of a transport. A core is linked by adding an implementation
 * of this interface to [TransportAdapterRegistry]. The app itself contains no
 * VPN implementation, so it cannot misreport a tunnel as active. */
interface TransportAdapter {
    val coreId: String
    val available: Boolean

    suspend fun connect(profile: Profile): Result<Unit>
    suspend fun disconnect(): Result<Unit>
    fun status(): String
}

object TransportAdapterRegistry {
    private val adapters = linkedMapOf<String, TransportAdapter>()

    fun register(adapter: TransportAdapter) {
        adapters[adapter.coreId] = adapter
    }

    fun get(coreId: String): TransportAdapter? = adapters[coreId]

    fun isAvailable(coreId: String): Boolean = adapters[coreId]?.available == true

    fun all(): List<TransportAdapter> = adapters.values.toList()

    fun clear() {
        adapters.clear()
    }
}

/** Default adapter for every core that has not been linked yet. */
class UnlinkedAdapter(override val coreId: String) : TransportAdapter {
    override val available: Boolean = false

    override suspend fun connect(profile: Profile): Result<Unit> =
        Result.failure(IllegalStateException("Core '$coreId' is not linked"))

    override suspend fun disconnect(): Result<Unit> = Result.success(Unit)

    override fun status(): String = "not linked"
}
