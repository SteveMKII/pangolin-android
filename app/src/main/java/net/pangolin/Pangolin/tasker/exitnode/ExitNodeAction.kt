package net.pangolin.Pangolin.tasker.exitnode

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.getValue
import com.joaomgcd.taskerpluginlibrary.action.TaskerPluginRunnerAction
import com.joaomgcd.taskerpluginlibrary.config.TaskerPluginConfig
import com.joaomgcd.taskerpluginlibrary.config.TaskerPluginConfigHelperNoOutput
import com.joaomgcd.taskerpluginlibrary.input.TaskerInput
import com.joaomgcd.taskerpluginlibrary.runner.TaskerPluginResult
import com.joaomgcd.taskerpluginlibrary.runner.TaskerPluginResultError
import com.joaomgcd.taskerpluginlibrary.runner.TaskerPluginResultSucess
import kotlinx.coroutines.runBlocking
import net.pangolin.Pangolin.tasker.exitnode.ui.ExitNodeSelector
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import net.pangolin.Pangolin.ui.theme.PangolinTheme
import net.pangolin.Pangolin.util.TunnelManager

class ExitNodeActionHelper(config: TaskerPluginConfig<ExitNodeInput>) :
    TaskerPluginConfigHelperNoOutput<ExitNodeInput, ExitNodeActionRunner>(config) {
    override val inputClass: Class<ExitNodeInput> get() = ExitNodeInput::class.java
    override val runnerClass: Class<ExitNodeActionRunner> get() = ExitNodeActionRunner::class.java
    override val addDefaultStringBlurb = false
    override fun addToStringBlurb(input: TaskerInput<ExitNodeInput>, blurbBuilder: StringBuilder) {
        blurbBuilder.append("Current Node:")
        val input = input.regular
        val displayText =
            if (input.id == null) " None" else "\n ID: ${input.id}\n Name: ${input.name ?: "Unknown"}"
        blurbBuilder.append(displayText)
    }
}


class ExitNodeAction : ComponentActivity(), TaskerPluginConfig<ExitNodeInput> {
    override val context: Context get() = applicationContext
    private val taskerHelper by lazy { ExitNodeActionHelper(this) }
    private var currentInput = ExitNodeInput(null)

    override fun assignFromInput(input: TaskerInput<ExitNodeInput>) {
        currentInput = input.regular
    }

    override val inputForTasker: TaskerInput<ExitNodeInput>
        get() = TaskerInput(currentInput)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        taskerHelper.onCreate()


        setContent {
            PangolinTheme(dynamicColor = false) {
                Scaffold { innerPadding ->
                    val tunnelManager = TunnelManager.getInstance() ?: return@Scaffold
                    val exitNodeState by tunnelManager.exitNodeState.collectAsState()
                    val currentSelectedNode =
                        exitNodeState.nodes.find { it.siteResourceId == exitNodeState.activeId }

                    Column(modifier = Modifier.padding(innerPadding)) {
                        ExitNodeSelector(
                            currentNode = currentSelectedNode,
                            exitNodes = exitNodeState.nodes
                        ) {
                            currentInput = it
                            taskerHelper.finishForTasker()
                        }
                    }
                }
            }
        }
    }
}

class ExitNodeActionRunner : TaskerPluginRunnerAction<ExitNodeInput, Unit>() {
    override fun run(
        context: Context,
        input: TaskerInput<ExitNodeInput>
    ): TaskerPluginResult<Unit> {
        val selectedNodeId = input.regular.id
        val tunnelManager = TunnelManager.getInstance() ?: return TaskerPluginResultError(
            -1,
            "Failed to get tunnel manager"
        )

        val node = tunnelManager.exitNodeState.value.nodes.find {
            it.siteResourceId == selectedNodeId
        }

        runBlocking {
            if (node == null) {
                tunnelManager.disableExitNode()
            } else {
                tunnelManager.selectExitNode(node)
            }
        }

        return TaskerPluginResultSucess()
    }
}
