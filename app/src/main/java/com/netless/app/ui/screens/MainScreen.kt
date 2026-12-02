package com.netless.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import com.netless.app.core.TransportAdapterRegistry
import com.netless.app.data.Profile
import com.netless.app.data.ProfileStore
import com.netless.app.deploy.DeployTarget
import com.netless.app.deploy.ScriptDeployRunner
import com.netless.app.transport.TransportCatalog
import com.netless.app.transport.TransportDescriptor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<TransportDescriptor?>(null) }
    var deployHost by remember { mutableStateOf("") }
    var deployStatus by remember { mutableStateOf("") }
    var profileCount by remember { mutableStateOf(ProfileStore.size()) }
    val scope = rememberCoroutineScope()
    val deployRunner = remember { ScriptDeployRunner() }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { TopAppBar(title = { Text("Netless") }) },
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    label = { Text("Search protocol") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                )
            }

            item {
                val count = profileCount
                Text(
                    text = "Profiles: $count",
                    style = MaterialTheme.typography.titleMedium,
                )
            }

            items(TransportCatalog.matching(query)) { transport ->
                TransportCard(
                    transport = transport,
                    onSelect = { selected = it },
                    onConnect = {
                        scope.launch {
                            val adapter = TransportAdapterRegistry.get(transport.id)
                            val result = adapter?.connect(
                                Profile(
                                    id = transport.id,
                                    name = transport.name,
                                    transportId = transport.id,
                                    config = "",
                                ),
                            )
                            deployStatus = result?.exceptionOrNull()?.message ?: "connected"
                        }
                    },
                    onAddProfile = {
                        ProfileStore.add(
                            Profile(
                                id = "${transport.id}-${System.currentTimeMillis()}",
                                name = transport.name,
                                transportId = transport.id,
                                config = "",
                            ),
                        )
                        profileCount = ProfileStore.size()
                    },
                )
            }

            item {
                selected?.let { transport ->
                    Text(
                        text = "Selected: ${transport.name} — ${transport.summary}",
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }

            item {
                OutlinedTextField(
                    value = deployHost,
                    onValueChange = { deployHost = it },
                    label = { Text("VPS host") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                )
            }

            item {
                Button(
                    onClick = {
                        val id = selected?.id
                        if (id == null) {
                            deployStatus = "Select a protocol first"
                        } else if (deployHost.isBlank()) {
                            deployStatus = "Enter a VPS host"
                        } else {
                            scope.launch {
                                val result = deployRunner.deploy(
                                    DeployTarget(host = deployHost.trim()),
                                    coreId = id,
                                )
                                deployStatus = result.message
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Deploy core to VPS")
                }
            }

            item {
                if (deployStatus.isNotEmpty()) {
                    Text(deployStatus, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
private fun TransportCard(
    transport: TransportDescriptor,
    onSelect: (TransportDescriptor) -> Unit,
    onConnect: () -> Unit,
    onAddProfile: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = { onSelect(transport) },
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(transport.name, style = MaterialTheme.typography.titleMedium)
            Text(transport.summary, style = MaterialTheme.typography.bodySmall)
            Text(
                "${transport.family.name} · ${transport.language.label} · ${transport.status.label}",
                style = MaterialTheme.typography.labelSmall,
            )
            Text(transport.source, style = MaterialTheme.typography.labelSmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onConnect) { Text("Connect") }
                Button(onClick = onAddProfile) { Text("Add profile") }
            }
        }
    }
}
