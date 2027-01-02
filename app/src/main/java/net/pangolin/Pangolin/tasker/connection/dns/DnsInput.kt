package net.pangolin.Pangolin.tasker.connection.dns

import kotlinx.serialization.Serializable
import com.joaomgcd.taskerpluginlibrary.input.TaskerInputField
import com.joaomgcd.taskerpluginlibrary.input.TaskerInputRoot
import kotlinx.serialization.InternalSerializationApi

@OptIn(InternalSerializationApi::class)
@Serializable
@TaskerInputRoot
class DnsInput @JvmOverloads constructor(
    @TaskerInputField("dns") val dns: String = "",
)
