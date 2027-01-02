package net.pangolin.Pangolin.tasker.connection.dns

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
import net.pangolin.Pangolin.tasker.connection.dns.ui.DnsInputField
import net.pangolin.Pangolin.ui.theme.PangolinTheme
import net.pangolin.Pangolin.util.ConfigManager
import net.pangolin.Pangolin.util.DnsServerAddress
import net.pangolin.Pangolin.util.ScopedPreferenceDataStore

class SecondaryDnsActionHelper(config: TaskerPluginConfig<DnsInput>) :
    TaskerPluginConfigHelperNoOutput<DnsInput, SecondaryDnsActionRunner>(config) {
    override val inputClass: Class<DnsInput> get() = DnsInput::class.java
    override val runnerClass: Class<SecondaryDnsActionRunner> get() = SecondaryDnsActionRunner::class.java
}

class SetSecondaryDnsAction : ComponentActivity(), TaskerPluginConfig<DnsInput> {
    override val context: Context get() = applicationContext
    private val taskerHelper by lazy { SecondaryDnsActionHelper(this) }
    private var currentInput = DnsInput()

    override fun assignFromInput(input: TaskerInput<DnsInput>) {
        currentInput = input.regular
    }

    override val inputForTasker: TaskerInput<DnsInput>
        get() = TaskerInput(currentInput)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        taskerHelper.onCreate()

        setContent {
            PangolinTheme(dynamicColor = false) {
                Scaffold { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        DnsInputField { dns ->
                            currentInput = DnsInput(dns = dns)
                            taskerHelper.finishForTasker()
                        }
                    }
                }
            }
        }
    }
}

class SecondaryDnsActionRunner : TaskerPluginRunnerAction<DnsInput, Unit>() {
    override fun run(context: Context, input: TaskerInput<DnsInput>): TaskerPluginResult<Unit> {
        val dns = input.regular.dns
        if (dns.isNotBlank() && !DnsServerAddress.isValid(dns)) {
            return TaskerPluginResultError(-1, "Invalid IPv4/IPv6 address: $dns")
        }
        val configManager = ConfigManager.getInstance(context)
        val scopedStore = ScopedPreferenceDataStore(configManager)
        scopedStore.putString(ScopedPreferenceDataStore.KEY_PRIMARY_DNS, dns)
        return TaskerPluginResultSucess()
    }
}
