package net.pangolin.Pangolin.tasker.connection.mtu

import kotlinx.serialization.Serializable
import com.joaomgcd.taskerpluginlibrary.input.TaskerInputField
import com.joaomgcd.taskerpluginlibrary.input.TaskerInputRoot
import kotlinx.serialization.InternalSerializationApi

@OptIn(InternalSerializationApi::class)
@Serializable
@TaskerInputRoot
class MtuInput @JvmOverloads constructor(
    @TaskerInputField("mtu") val mtu: String = "",
)
