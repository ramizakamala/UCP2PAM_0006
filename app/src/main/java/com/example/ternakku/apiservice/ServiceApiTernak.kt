package com.example.ternakku.apiservice

import com.example.ternakku.modeldata.PermintaanDaftar
import com.example.ternakku.modeldata.PermintaanLogin
import com.example.ternakku.modeldata.PermintaanTernak
import com.example.ternakku.modeldata.ResponsDaftar
import com.example.ternakku.modeldata.ResponsDaftarTernak
import com.example.ternakku.modeldata.ResponsLogin
import com.example.ternakku.modeldata.ResponsPesan
import com.example.ternakku.modeldata.ResponsTernak
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ServiceApiTernak {

    @POST("api/v1/auth/register")
    suspend fun daftar(@Body data: PermintaanDaftar): ResponsDaftar

    @POST("api/v1/auth/login")
    suspend fun login(@Body data: PermintaanLogin): ResponsLogin

    @GET("api/v1/hewan")
    suspend fun getDaftarTernak(): ResponsDaftarTernak

    @GET("api/v1/hewan/{id}")
    suspend fun getSatuTernak(@Path("id") id: Int): ResponsTernak

    @POST("api/v1/hewan")
    suspend fun postTernak(@Body data: PermintaanTernak): ResponsTernak

    @PUT("api/v1/hewan/{id}")
    suspend fun editTernak(@Path("id") id: Int, @Body data: PermintaanTernak): ResponsTernak

    @DELETE("api/v1/hewan/{id}")
    suspend fun hapusTernak(@Path("id") id: Int): ResponsPesan
}
