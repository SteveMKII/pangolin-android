package net.pangolin.Pangolin.tasker.connection.alias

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

class EnableAliasesActionHelper(config: TaskerPluginConfig<Unit>) :
    TaskerPluginConfigHelperNoOutputOrInput<EnableAliasesActionRunner>(config) {
    override val runnerClass: Class<EnableAliasesActionRunner> get() = EnableAliasesActionRunner::class.java
    override fun addToStringBlurb(input: TaskerInput<Unit>, blurbBuilder: StringBuilder) {
        blurbBuilder.append("Enable Aliases (DNS Override)")
    }
}

class EnableAliasesAction : ComponentActivity(), TaskerPluginConfigNoInput {
    override val context: Context get() = applicationContext
    private val taskerHelper by lazy { EnableAliasesActionHelper(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        taskerHelper.onCreate()
        taskerHelper.finishForTasker()
    }
}

class EnableAliasesActionRunner : TaskerPluginRunnerActionNoOutputOrInput() {
    override fun run(context: Context, input: TaskerInput<Unit>): TaskerPluginResult<Unit> {
        val configManager = ConfigManager.getInstance(context)
        val scopedStore = ScopedPreferenceDataStore(configManager)
        scopedStore.putBoolean(ScopedPreferenceDataStore.KEY_OVERRIDE_DNS, true)
        return TaskerPluginResultSucess()
    }
}
