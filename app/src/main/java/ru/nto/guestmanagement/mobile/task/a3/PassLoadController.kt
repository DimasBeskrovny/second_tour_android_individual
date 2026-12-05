package ru.nto.guestmanagement.mobile.task.a3

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.nto.guestmanagement.mobile.data.PassRepository
import ru.nto.guestmanagement.mobile.model.PassScreenState
import ru.nto.guestmanagement.mobile.model.PassScreenState.Content
import ru.nto.guestmanagement.mobile.model.PassScreenState.InitialError
import ru.nto.guestmanagement.mobile.model.PassScreenState.InitialLoading
import java.util.concurrent.atomic.AtomicBoolean

class PassLoadController(
    private val repository: PassRepository,
    private val scope: CoroutineScope,
) {
    private val started = AtomicBoolean()
    private val screen = MutableStateFlow<PassScreenState>(InitialLoading)
    val state: StateFlow<PassScreenState> = screen.asStateFlow()

    fun start() {
        if (started.compareAndSet(false, true)) load()
    }

    fun refresh() {
        val content = screen.value as? Content ?: return
        if (content.isRefreshing) return
        if (screen.compareAndSet(content, content.copy(isRefreshing = true))) load(content)
    }

    fun retry() {
        val error = screen.value as? InitialError ?: return
        if (screen.compareAndSet(error, InitialLoading)) load()
    }

    private fun load(previous: Content? = null) {
        scope.launch {
            screen.value = repository.load().fold(
                onSuccess = { Content(it, isRefreshing = false, isOffline = false) },
                onFailure = {
                    previous?.copy(isRefreshing = false, isOffline = true)
                        ?: InitialError(it.message ?: "Не удалось загрузить пропуск")
                },
            )
        }
    }
}
