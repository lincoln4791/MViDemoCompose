package com.example.mvidemocompose

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*

class CounterViewModel : ViewModel() {

    private val _state = MutableStateFlow(CounterState())
    val state: StateFlow<CounterState> = _state.asStateFlow()

    fun handleIntent(intent: CounterIntent) {
        when (intent) {
            is CounterIntent.Increment -> _state.value = _state.value.copy(
                count = _state.value.count + 1
            )
            is CounterIntent.Decrement -> _state.value = _state.value.copy(
                count = _state.value.count - 1
            )
            is CounterIntent.Reset -> _state.value = CounterState()
        }
    }
}
