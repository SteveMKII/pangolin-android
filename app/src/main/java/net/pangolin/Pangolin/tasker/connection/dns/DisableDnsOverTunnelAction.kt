package net.pangolin.Pangolin.tasker.connection.dns

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import com.joaomgcd.taskerpluginlibrary.action.TaskerPluginRunnerActionNoOutputOrInput
import com.joaomgcd.taskerpluginlibrary.config.TaskerPluginConfig
import com.joaomgcd.taskerpluginlibrary.config.TaskerPluginConfigHelperNoOutputOrInput
import com.joaomgcd.taskerpluginlibrary.config.TaskerPluginConfigNoInput
import com.joaomgcd.taskerpluginlibrary.input.TaskerInput
import com.joaomgcd.taskerpluginlibrary.runner.TaskerPluginResult
import com.joaomgcd.taskerpluginlibrary.runner.TaskerPluginResultSucess
import net.pangolin.Pangolin.util.ConfigManager
import net.pangolin.Pangolin.util.ScopedPreferenceDataStore

class DisableDnsOverTunnelActionHelper(config: TaskerPluginConfig<Unit>) :
    TaskerPluginConfigHelperNoOutputOrInput<DisableDnsOverTunnelActionRunner>(config) {
    override val runnerClass: Class<DisableDnsOverTunnelActionRunner> get() = DisableDnsOverTunnelActionRunner::class.java
    override fun addToStringBlurb(input: TaskerInput<Unit>, blurbBuilder: StringBuilder) {
        blurbBuilder.append("Disable DNS Over Tunnel")
    }
}

class DisableDnsOverTunnelAction : ComponentActivity(), TaskerPluginConfigNoInput {
    override val context: Context get() = applicationContext
    private val taskerHelper by lazy { DisableDnsOverTunnelActionHelper(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        taskerHelper.onCreate()
        taskerHelper.finishForTasker()
    }
}

class DisableDnsOverTunnelActionRunner : TaskerPluginRunnerActionNoOutputOrInput() {
    override fun run(context: Context, input: TaskerInput<Unit>): TaskerPluginResult<Unit> {
        val configManager = ConfigManager.getInstance(context)
        val scopedStore = ScopedPreferenceDataStore(configManager)
        scopedStore.putBoolean(ScopedPreferenceDataStore.KEY_TUNNEL_DNS, false)
        return TaskerPluginResultSucess()
    }
}
