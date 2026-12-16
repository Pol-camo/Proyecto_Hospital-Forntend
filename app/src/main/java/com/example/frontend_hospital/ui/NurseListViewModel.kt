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

// Estados posibles de la pantalla de la lista
sealed interface NurseListUiState {
    data class Success(val nurses: List<Nurse>) : NurseListUiState
    object Error : NurseListUiState
    object Loading : NurseListUiState
}

class NurseListViewModel : ViewModel() {
    var nurseListUiState: NurseListUiState by mutableStateOf(NurseListUiState.Loading)
        private set

    // Al crear el ViewModel pedimos la lista al back-end
    init {
        getNurses()
    }

    fun getNurses() {
        viewModelScope.launch {
            nurseListUiState = NurseListUiState.Loading
            try {
                val nurses = RemoteConnection.apiNurse.getAllNurses()
                Log.d("NurseList", "RESPUESTA ${nurses.size} enfermeros")
                nurseListUiState = NurseListUiState.Success(nurses)
            } catch (e: Exception) {
                Log.d("NurseList", "ERROR ${e.message}")
                nurseListUiState = NurseListUiState.Error
            }
        }
    }
}
