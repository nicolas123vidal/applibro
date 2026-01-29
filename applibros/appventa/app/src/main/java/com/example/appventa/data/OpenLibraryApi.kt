package com.example.appventa.data

import com.example.appventa.model.OpenLibraryResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface OpenLibraryApi {

    @GET("search.json")
    suspend fun buscarLibros(
        @Query("q") query: String
    ): OpenLibraryResponse
}