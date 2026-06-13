package com.example.dragonballcharacter.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dragonballcharacter.domain.usecase.GetCharacterDetailUseCase
import com.example.dragonballcharacter.ui.state.CharacterDetailUiState
import com.example.dragonballcharacter.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class CharacterDetailViewModel @Inject constructor(
    private val getCharacterDetailUseCase: GetCharacterDetailUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow<CharacterDetailUiState>(CharacterDetailUiState.Loading)
    val uiState: StateFlow<CharacterDetailUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val characterId = savedStateHandle.get<Int>("characterId") ?: return@launch
            getCharacterDetailUseCase(characterId)
                .collect { resource ->
                    when (resource) {
                        is Resource.Loading -> _uiState.value = CharacterDetailUiState.Loading
                        is Resource.Success -> {
                            resource.data?.let {
                                _uiState.value = CharacterDetailUiState.Success(it)
                            }
                        }
                        is Resource.Error -> _uiState.value = CharacterDetailUiState.Error(resource.message)
                    }
                }
        }
    }
}
