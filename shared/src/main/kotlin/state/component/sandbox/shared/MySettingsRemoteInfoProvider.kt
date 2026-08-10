package state.component.sandbox.shared

import com.intellij.ide.settings.RemoteSettingInfo
import com.intellij.ide.settings.RemoteSettingInfoProvider

class MySettingsRemoteInfoProvider : RemoteSettingInfoProvider {
    override fun getRemoteSettingsInfo() = mapOf(
        "MySettings" to RemoteSettingInfo(direction = RemoteSettingInfo.Direction.InitialFromBackend)
    )
}