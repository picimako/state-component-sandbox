package state.component.sandbox.backend

import com.intellij.icons.AllIcons
import com.intellij.ide.IconProvider
import com.intellij.openapi.components.service
import com.intellij.openapi.project.DumbAware
import com.intellij.psi.PsiElement
import com.intellij.psi.xml.XmlFile
import state.component.sandbox.shared.MySettings
import javax.swing.Icon

/**
 * A test icon provider to see if the settings are getting applied on the backend.
 */
internal class MyIconProvider : IconProvider(), DumbAware {
  override fun getIcon(element: PsiElement, flags: Int): Icon? {
    val settings = element.project.service<MySettings>()

    return if (settings.isSecondOption && element is XmlFile) AllIcons.FileTypes.Image else null
  }
}

