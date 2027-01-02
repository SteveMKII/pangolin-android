package net.pangolin.Pangolin.tasker.connection.dns.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.pangolin.Pangolin.ui.theme.PangolinTheme
import net.pangolin.Pangolin.util.DnsServerAddress

@Composable
fun DnsInputField(onUpdate: (server: String) -> Unit) {
    var dns by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = dns,
            onValueChange = {
                dns = it
                isError = false
            },
            placeholder = { Text("eg: 1.1.1.1 or 2606:4700::1111") },
            label = { Text("Set DNS Server (blank for default)") },
            modifier = Modifier.fillMaxWidth(),
            isError = isError,
            supportingText = {
                if (isError) {
                    Text(
                        text = "Invalid IPv4 or IPv6 address",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        )
        Button(
            onClick = {
                val isValid = DnsServerAddress.isValid(dns)
                        || dns.startsWith("%")
                        || dns.isBlank()
                if (!isValid) {
                    isError = true
                    return@Button
                }
                onUpdate(dns)

            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save")
        }
    }
}

@Preview
@Composable
fun DnsInputFieldPreview() {
    PangolinTheme(true, false) {
        DnsInputField({})
    }
}