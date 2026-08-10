package state.component.sandbox.shared

import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.Service
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage
import com.intellij.openapi.project.Project

@State(name = "MySettings", storages = [Storage(value = "mySettings.xml")])
@Service(Service.Level.PROJECT)
class MySettings(private val project: Project) : PersistentStateComponent<MyState> {

    @Volatile
    private var state: MyState = MyState()

    var isFirstOption: Boolean
        get() = state.isFirstOption
        set(value) { state.isFirstOption = value }

    var isSecondOption: Boolean
        get() = state.isSecondOption
        set(value) { state.isSecondOption = value }

    override fun getState(): MyState {
        return state
    }

    override fun loadState(state: MyState) {
        this.state = state
    }

    override fun noStateLoaded() {
        loadState(MyState())
    }
}

class MyState {
    var isFirstOption: Boolean = true
    var isSecondOption: Boolean = false
}