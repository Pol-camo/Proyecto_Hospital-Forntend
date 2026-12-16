package com.example.frontend_hospital.ui

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.frontend_hospital.data.Nurse
import com.example.frontend_hospital.data.RemoteConnection
import kotlinx.coroutines.launch
import retrofit2.HttpException

// Estados posibles de la pantalla de búsqueda
sealed interface SearchUiState {
    data class Success(val nurse: Nurse) : SearchUiState
    object NotFound : SearchUiState
    object Error : SearchUiState
    object Loading : SearchUiState
    object Start : SearchUiState // todavía no se ha buscado nada
}

class SearchViewModel : ViewModel() {
    // Texto que escribe el usuario en el buscador
    var query: String by mutableStateOf("")
        private set

    var searchUiState: SearchUiState by mutableStateOf(SearchUiState.Start)
        private set

    fun updateQuery(newQuery: String) {
        query = newQuery
    }

    // Busca en el back-end un enfermero por su nombre completo o su usuario
    fun searchNurse() {
        if (query.isBlank()) return
        viewModelScope.launch {
            searchUiState = SearchUiState.Loading
            try {
                val nurse = RemoteConnection.apiNurse.getNurseByName(query.trim())
                Log.d("Search", "RESPUESTA ${nurse.full_name}")
                searchUiState = SearchUiState.Success(nurse)
            } catch (e: HttpException) {
                // El back-end responde 404 cuando no encuentra ningún enfermero
                Log.d("Search", "RESPUESTA ${e.code()}")
                searchUiState = if (e.code() == 404) SearchUiState.NotFound else SearchUiState.Error
            } catch (e: Exception) {
                Log.d("Search", "ERROR ${e.message}")
                searchUiState = SearchUiState.Error
            }
        }
    }
}
