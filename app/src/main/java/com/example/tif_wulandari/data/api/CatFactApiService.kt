package com.example.tif_wulandari.data.api

import com.example.tif_wulandari.data.model.CatFactModel
import retrofit2.http.GET

interface CatFactApiService {
    @GET("fact")
    suspend fun getCatFact(): CatFactModel
}