package com.netless.app.deploy

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

data class DeployTarget(
    val host: String,
    val port: Int = 22,
    val user: String = "root",
    val password: String? = null,
    val privateKey: String? = null,
)

data class DeployResult(
    val ok: Boolean,
    val message: String,
)

/**
 * Server deployment over SSH. The app ships no SSH client of its own: this
 * seam is where a core's deploy script is invoked. Keeping it as a separate
 * interface lets UI and tests work without a real VPS.
 */
interface DeployRunner {
    suspend fun deploy(target: DeployTarget, coreId: String): DeployResult
}

class ScriptDeployRunner : DeployRunner {
    override suspend fun deploy(target: DeployTarget, coreId: String): DeployResult =
        withContext(Dispatchers.IO) {
            DeployResult(
                ok = false,
                message = "Core '$coreId' deploy script is not bundled. " +
                    "Link the core from examples/$coreId to enable deployment.",
            )
        }
}

class FakeDeployRunner(
    private val result: DeployResult = DeployResult(true, "ok"),
) : DeployRunner {
    override suspend fun deploy(target: DeployTarget, coreId: String): DeployResult = result
}
