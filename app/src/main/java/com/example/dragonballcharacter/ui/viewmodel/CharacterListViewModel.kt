package com.example.dragonballcharacter.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dragonballcharacter.domain.usecase.GetCharactersUseCase
import com.example.dragonballcharacter.ui.state.CharacterListUiState
import com.example.dragonballcharacter.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class CharacterListViewModel @Inject constructor(
    private val getCharactersUseCase: GetCharactersUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<CharacterListUiState>(CharacterListUiState.Loading)
    val uiState: StateFlow<CharacterListUiState> = _uiState.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    init {
        loadCharacters()
    }

    fun loadCharacters() {
        viewModelScope.launch {
            getCharactersUseCase()
                .onStart { _uiState.value = CharacterListUiState.Loading }
                .collect { resource ->
                    when (resource) {
                        is Resource.Loading -> _uiState.value = CharacterListUiState.Loading
                        is Resource.Success -> _uiState.value = CharacterListUiState.Success(resource.data)
                        is Resource.Error   -> _uiState.value = CharacterListUiState.Error(resource.message)
                    }
                }
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _isRefreshing.value = true
            getCharactersUseCase()
                .collect { resource ->
                    when (resource) {
                        is Resource.Success -> {
                            _uiState.value = CharacterListUiState.Success(resource.data)
                            _isRefreshing.value = false
                        }
                        is Resource.Error -> {
                            _uiState.value = CharacterListUiState.Error(resource.message)
                            _isRefreshing.value = false
                        }
                        else -> Unit
                    }
                }
        }
    }
}
