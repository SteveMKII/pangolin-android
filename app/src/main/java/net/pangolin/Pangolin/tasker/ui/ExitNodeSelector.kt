package net.pangolin.Pangolin.tasker.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.pangolin.Pangolin.ui.theme.PangolinTheme
import net.pangolin.Pangolin.util.SiteResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExitNodeSelector(
    currentNode: SiteResource?,
    exitNodes: List<SiteResource> = emptyList(),
    onSelect: (id: Int?) -> Unit
) {

    var expanded by remember { mutableStateOf(false) }
    var selectedNode by remember { mutableStateOf(currentNode) }

    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = it }
        ) {
            OutlinedTextField(
                value = selectedNode?.name ?: "None",
                onValueChange = {},
                readOnly = true,
                label = { Text("Select Exit Node") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                DropdownMenuItem(
                    text = { Text("None") },
                    onClick = {
                        selectedNode = null
                        expanded = false
                    }
                )
                exitNodes.forEach { node ->
                    DropdownMenuItem(
                        text = { Text(node.name) },
                        onClick = {
                            selectedNode = node
                            expanded = false
                        }
                    )
                }
            }
        }

        Button(
            onClick = { onSelect(selectedNode?.siteResourceId) },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Save")
        }
    }
}

@Preview
@Composable
fun ExitNodeSelectorPreview() {
    PangolinTheme(darkTheme = true, dynamicColor = false) {
        ExitNodeSelector(currentNode = null,emptyList(), {})

    }
}