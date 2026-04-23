package com.example.controles

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel

class MainViewModel(private val savedStateHandle: SavedStateHandle) : ViewModel() {

    var contador: Int
        get() = savedStateHandle["contador"] ?: 0
        set(value) {
            savedStateHandle["contador"] = value
        }
}