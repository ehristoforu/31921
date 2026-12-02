package com.netless.app

import com.netless.app.core.TransportAdapterRegistry
import com.netless.app.core.UnlinkedAdapter
import com.netless.app.data.Profile
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AdapterRegistryTest {
    @Test
    fun unlinked_adapter_reports_failure() = runBlocking {
        val adapter = UnlinkedAdapter("mrtt")
        assertFalse(adapter.available)
        val profile = Profile("1", "MRTT", "mrtt", "")
        assertTrue(adapter.connect(profile).isFailure)
    }

    @Test
    fun registry_tracks_availability() {
        TransportAdapterRegistry.clear()
        TransportAdapterRegistry.register(UnlinkedAdapter("csqtt"))
        assertFalse(TransportAdapterRegistry.isAvailable("csqtt"))
        assertFalse(TransportAdapterRegistry.isAvailable("missing"))
    }
}
