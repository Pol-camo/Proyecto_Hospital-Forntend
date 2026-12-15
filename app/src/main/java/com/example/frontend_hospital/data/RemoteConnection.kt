package com.example.frontend_hospital.data

import android.util.Log
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Conexión con el back-end. Uso desde un ViewModel:
// viewModelScope.launch {
//     try {
//         val nurses = RemoteConnection.apiNurse.getAllNurses()
//     } catch (e: Exception) {
//         Log.d("exemple", "ERROR ${e.message}")
//     }
// }
object RemoteConnection {

    // Muestra en el Logcat las cabeceras y el código de cada respuesta para depurar errores
    private val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request()
            val response = chain.proceed(request)
            val headers = response.headers
            for (name in headers.names()) {
                Log.d("RemoteConnection", "HEADERS: $name: ${headers[name]}")
            }
            Log.d("RemoteConnection", "Status Code: ${response.code}")
            response // Devuelve la respuesta para continuar con la ejecución normal
        }
        .build()

    // Localhost dentro del emulador no es tu PC: usamos 10.0.2.2
    private val connection = Retrofit.Builder()
        .baseUrl("http://10.0.2.2:8080/")
        .addConverterFactory(GsonConverterFactory.create())
        .client(client)
        .build()

    val apiNurse: NurseApiEndpoints = connection.create(NurseApiEndpoints::class.java)
}
