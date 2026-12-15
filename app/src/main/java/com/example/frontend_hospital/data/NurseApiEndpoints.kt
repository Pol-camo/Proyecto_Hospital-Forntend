package com.example.frontend_hospital.data

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

// Endpoints del NurseController del back-end
interface NurseApiEndpoints {

    // GET http://10.0.2.2:8080/nurse/index
    @GET("nurse/index")
    suspend fun getAllNurses(): List<Nurse>

    // GET http://10.0.2.2:8080/nurse/name/{name}
    @GET("nurse/name/{name}")
    suspend fun getNurseByName(@Path("name") name: String): Nurse

    // GET http://10.0.2.2:8080/nurse/{id}
    @GET("nurse/{id}")
    suspend fun getNurseById(@Path("id") id: Int): Nurse

    // POST http://10.0.2.2:8080/nurse/login?user=...&password=...
    // Si el usuario o la contraseña no son correctos, el back-end devuelve 401 y salta el catch
    @POST("nurse/login")
    suspend fun login(
        @Query("user") user: String,
        @Query("password") password: String
    ): Boolean

    // POST http://10.0.2.2:8080/nurse/add?name=...&user=...&password=...
    @POST("nurse/add")
    suspend fun addNurse(
        @Query("name") name: String,
        @Query("user") user: String,
        @Query("password") password: String
    )

    // PUT http://10.0.2.2:8080/nurse/{id} enviando el enfermero en JSON
    @Headers("Accept: application/json", "Content-Type: application/json")
    @PUT("nurse/{id}")
    suspend fun updateNurse(@Path("id") id: Int, @Body nurse: Nurse): Nurse

    // DELETE http://10.0.2.2:8080/nurse/{id}
    // El back-end responde 204 sin contenido: comprobar con response.isSuccessful
    @DELETE("nurse/{id}")
    suspend fun deleteNurse(@Path("id") id: Int): Response<Unit>
}
