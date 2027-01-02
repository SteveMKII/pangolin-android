package net.pangolin.Pangolin.tasker.exitnode

import kotlinx.serialization.Serializable
import com.joaomgcd.taskerpluginlibrary.input.TaskerInputField
import com.joaomgcd.taskerpluginlibrary.input.TaskerInputRoot
import kotlinx.serialization.InternalSerializationApi

@OptIn(InternalSerializationApi::class)
@Serializable
@TaskerInputRoot
class ExitNodeInput @JvmOverloads constructor(
    @TaskerInputField("id") val id: Int? = null,
    @TaskerInputField("name") val name: String? = null
)
