package com.example.tif_wulandari.data.api

import com.example.tif_wulandari.data.model.PhotoModel
import retrofit2.http.GET

interface PhotoApiService {
    @GET("list")
    suspend fun getPhotos(): List<PhotoModel>
}