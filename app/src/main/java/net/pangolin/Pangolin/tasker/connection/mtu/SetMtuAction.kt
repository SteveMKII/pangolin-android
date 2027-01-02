package net.pangolin.Pangolin.tasker.connection.mtu

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.joaomgcd.taskerpluginlibrary.action.TaskerPluginRunnerAction
import com.joaomgcd.taskerpluginlibrary.config.TaskerPluginConfig
import com.joaomgcd.taskerpluginlibrary.config.TaskerPluginConfigHelperNoOutput
import com.joaomgcd.taskerpluginlibrary.input.TaskerInput
import com.joaomgcd.taskerpluginlibrary.runner.TaskerPluginResult
import com.joaomgcd.taskerpluginlibrary.runner.TaskerPluginResultError
import com.joaomgcd.taskerpluginlibrary.runner.TaskerPluginResultSucess
import net.pangolin.Pangolin.tasker.connection.mtu.ui.MtuInputField
import net.pangolin.Pangolin.ui.theme.PangolinTheme
import net.pangolin.Pangolin.util.ConfigManager
import net.pangolin.Pangolin.util.ScopedPreferenceDataStore

class MtuActionHelper(config: TaskerPluginConfig<MtuInput>) :
    TaskerPluginConfigHelperNoOutput<MtuInput, MtuActionRunner>(config) {
    override val inputClass: Class<MtuInput> get() = MtuInput::class.java
    override val runnerClass: Class<MtuActionRunner> get() = MtuActionRunner::class.java
    override val addDefaultStringBlurb = false
    override fun addToStringBlurb(input: TaskerInput<MtuInput>, blurbBuilder: StringBuilder) {
        blurbBuilder.append("Set MTU: ")
        val mtu = input.regular.mtu
        val displayText = mtu.ifBlank { "Default (1280)" }
        blurbBuilder.append(displayText)
    }
}

class SetMtuAction : ComponentActivity(), TaskerPluginConfig<MtuInput> {
    override val context: Context get() = applicationContext
    private val taskerHelper by lazy { MtuActionHelper(this) }
    private var currentInput = MtuInput()

    override fun assignFromInput(input: TaskerInput<MtuInput>) {
        currentInput = input.regular
    }

    override val inputForTasker: TaskerInput<MtuInput>
        get() = TaskerInput(currentInput)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        taskerHelper.onCreate()
        setContent {
            PangolinTheme(dynamicColor = false) {
                Scaffold { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        MtuInputField {
                            currentInput = MtuInput(it)
                            taskerHelper.finishForTasker()
                        }
                    }
                }
            }
        }
    }
}

class MtuActionRunner : TaskerPluginRunnerAction<MtuInput, Unit>() {
    override fun run(context: Context, input: TaskerInput<MtuInput>): TaskerPluginResult<Unit> {
        val mtu = input.regular.mtu
        val isValid = mtu.toIntOrNull() in 576..65535 || mtu.isBlank()
        if (!isValid) {
            return TaskerPluginResultError(-1, "Invalid MTU value: $mtu (must be 576-65535)")
        }

        val configManager = ConfigManager.getInstance(context)
        val scopedStore = ScopedPreferenceDataStore(configManager)
        scopedStore.putString(ScopedPreferenceDataStore.KEY_MTU, mtu.ifBlank { null })
        return TaskerPluginResultSucess()
    }
}
