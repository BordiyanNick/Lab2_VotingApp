package com.example.lab2_votingapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab2_votingapp.model.VoteOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

class VoteViewModel : ViewModel() {

    private val _options = MutableStateFlow<List<VoteOption>>(emptyList())

    val sortedOptions: StateFlow<List<VoteOption>> = _options
        .map { list -> list.sortedByDescending { it.votes } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val leader: StateFlow<VoteOption?> = _options
        .map { list ->
            val maxVotes = list.maxOfOrNull { it.votes } ?: 0
            if (maxVotes > 0) {
                list.maxByOrNull { it.votes }
            } else {
                null
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    init {
        _options.value = listOf(
            VoteOption(name = "\uD83C\uDF55 Піца", votes = 0),
            VoteOption(name = "\uD83C\uDF63 Суші", votes = 0)
        )
    }

    fun addOption(name: String) {
        if (name.isNotBlank()) {
            _options.update { currentList ->
                currentList + VoteOption(name = name)
            }
        }
    }

    fun vote(id: String) {
        _options.update { currentList ->
            currentList.map { option ->
                if (option.id == id) {
                    option.copy(votes = option.votes + 1)
                } else {
                    option
                }
            }
        }
    }
}
