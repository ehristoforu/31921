package com.netless.app

import com.netless.app.transport.TransportCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TransportCatalogTest {
    @Test
    fun catalog_contains_all_local_projects() {
        assertEquals(12, TransportCatalog.all.size)
    }

    @Test
    fun ids_are_unique() {
        val ids = TransportCatalog.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
    }

    @Test
    fun lookup_by_id_works() {
        assertNotNull(TransportCatalog.byId("mrtt"))
        assertNotNull(TransportCatalog.byId("openflux"))
        assertNotNull(TransportCatalog.byId("webrtc-rs"))
    }

    @Test
    fun search_is_case_insensitive() {
        assertTrue(TransportCatalog.matching("WEBRTC").size >= 3)
        assertTrue(TransportCatalog.matching("turn").isNotEmpty())
    }

    @Test
    fun every_core_points_to_local_source() {
        TransportCatalog.all.forEach {
            assertTrue(it.source.startsWith("examples/"))
        }
    }
}
