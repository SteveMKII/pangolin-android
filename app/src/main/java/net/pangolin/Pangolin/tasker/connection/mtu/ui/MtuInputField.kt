package net.pangolin.Pangolin.tasker.connection.mtu.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.pangolin.Pangolin.ui.theme.PangolinTheme

@Composable
fun MtuInputField(onSave: (mtu: String) -> Unit) {
    var mtu by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = mtu, {
                mtu = it
                isError = false
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            placeholder = { Text("1280") },
            label = { Text("MTU size (blank for default)") },
            isError = isError,
            supportingText = {
                if (isError) {
                    Text(
                        text = "Must be between 576 and 65535",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        )
        Button(onClick = {
            val isValid = mtu.startsWith("%") || mtu.isBlank() || (mtu.toIntOrNull() in 576..65536)
            if (!isValid) {
                isError = true
                return@Button
            }
            onSave(mtu)
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Save")
        }
    }
}

@Preview
@Composable
fun MtuInputFieldPreview() {
    PangolinTheme(false, false) {
        MtuInputField({})
    }
}