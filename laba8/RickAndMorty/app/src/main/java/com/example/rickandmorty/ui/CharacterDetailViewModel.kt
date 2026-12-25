package com.example.rickandmorty.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rickandmorty.RickAndMortyApplication
import com.example.rickandmorty.data.CharacterRepository
import com.example.rickandmorty.model.CharacterDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface CharacterDetailUiState {
    object Loading : CharacterDetailUiState
    data class Success(val character: CharacterDto) : CharacterDetailUiState
    data class Error(val message: String) : CharacterDetailUiState
}

class CharacterDetailViewModel(
    private val repository: CharacterRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<CharacterDetailUiState>(CharacterDetailUiState.Loading)
    val uiState: StateFlow<CharacterDetailUiState> = _uiState.asStateFlow()

    fun loadCharacter(characterId: Int) {
        viewModelScope.launch {
            _uiState.value = CharacterDetailUiState.Loading
            _uiState.value = try {
                CharacterDetailUiState.Success(repository.getCharacterDetails(characterId))
            } catch (e: Exception) {
                CharacterDetailUiState.Error(e.message ?: "Ошибка загрузки персонажа")
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as RickAndMortyApplication
                CharacterDetailViewModel(app.container.characterRepository)
            }
        }
    }
}
