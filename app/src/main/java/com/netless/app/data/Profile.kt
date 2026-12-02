package com.netless.app.data

/** A connection profile. The wire format is intentionally inert: a profile
 * describes a transport and its encoded config; the adapter decodes it. */
data class Profile(
    val id: String,
    val name: String,
    val transportId: String,
    val config: String,
)

object ProfileStore {
    private val profiles = linkedMapOf<String, Profile>()

    fun all(): List<Profile> = profiles.values.toList()

    fun add(profile: Profile) {
        profiles[profile.id] = profile
    }

    fun remove(id: String) {
        profiles.remove(id)
    }

    fun clear() {
        profiles.clear()
    }

    fun size(): Int = profiles.size
}
