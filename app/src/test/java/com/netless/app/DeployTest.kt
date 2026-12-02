package com.netless.app

import com.netless.app.deploy.DeployTarget
import com.netless.app.deploy.FakeDeployRunner
import com.netless.app.deploy.ScriptDeployRunner
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DeployTest {
    @Test
    fun script_runner_reports_missing_core() = runBlocking {
        val result = ScriptDeployRunner().deploy(
            DeployTarget(host = "example.com"),
            coreId = "mrtt",
        )
        assertFalse(result.ok)
        assertTrue(result.message.contains("mrtt"))
    }

    @Test
    fun fake_runner_is_success() = runBlocking {
        val result = FakeDeployRunner().deploy(
            DeployTarget(host = "example.com"),
            coreId = "mrtt",
        )
        assertTrue(result.ok)
    }
}
