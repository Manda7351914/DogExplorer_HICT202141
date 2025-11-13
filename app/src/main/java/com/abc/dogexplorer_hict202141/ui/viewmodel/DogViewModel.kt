package com.abc.dogexplorer_hict202141.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abc.dogexplorer_hict202141.data.repository.DogRepository
import com.abc.dogexplorer_hict202141.data.network.RetrofitInstance
import com.abc.dogexplorer_hict202141.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DogViewModel : ViewModel() {

    private val repository = DogRepository(RetrofitInstance.apiService)

    private val _uiState = MutableStateFlow<UiState<List<String>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<String>>> = _uiState.asStateFlow()

    init {
        fetchDogImages()
    }

    fun fetchDogImages() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val response = repository.getRandomDogImages()
                _uiState.value = UiState.Success(response.message)
            } catch (e: Exception) {
                _uiState.value = UiState.Error("Failed to load dog images: ${e.message}")
            }
        }
    }

    fun retry() {
        fetchDogImages()
    }
}