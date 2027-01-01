package net.pangolin.Pangolin.tasker

import kotlinx.serialization.Serializable
import com.joaomgcd.taskerpluginlibrary.input.TaskerInputField
import com.joaomgcd.taskerpluginlibrary.input.TaskerInputRoot
import net.pangolin.Pangolin.util.SiteResource

@OptIn(kotlinx.serialization.InternalSerializationApi::class)
@Serializable
@TaskerInputRoot
class ExitNodeInput @JvmOverloads constructor(
    @TaskerInputField("id") val id: Int? = null,
    @TaskerInputField("name") val name: String? = null
)
