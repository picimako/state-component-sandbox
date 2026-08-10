package state.component.sandbox.frontend

import com.intellij.openapi.components.service
import com.intellij.openapi.options.Configurable
import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.DialogPanel
import com.intellij.ui.dsl.builder.bindSelected
import com.intellij.ui.dsl.builder.panel
import state.component.sandbox.shared.MySettings
import javax.swing.JComponent

internal class MyConfigurable(private val project: Project) : Configurable {
    private lateinit var panel: DialogPanel

    override fun getDisplayName(): String = "State Component Sandbox"
    override fun isModified(): Boolean = panel.isModified()
    override fun apply() = panel.apply()
    override fun reset() = panel.reset()

    override fun createComponent(): JComponent {
        val settings = project.service<MySettings>()
        panel = panel {
            row {
                checkBox("First option").bindSelected(settings::isFirstOption)
            }

            row {
                checkBox("Second option").bindSelected(settings::isSecondOption)
            }
        }
        return panel
    }
}