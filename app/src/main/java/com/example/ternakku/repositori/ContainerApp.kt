package com.example.ternakku.repositori

import android.app.Application
import android.content.Context
import com.example.ternakku.apiservice.AuthInterceptor
import com.example.ternakku.apiservice.ServiceApiTernak
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit

interface ContainerApp {
    val repositoryAuth: RepositoryAuth
    val repositoryTernak: RepositoryTernak
}

private val json = Json {
    ignoreUnknownKeys = true
    isLenient = true
}

class DefaultContainerApp(context: Context) : ContainerApp {

    private val baseUrl = "http://10.0.2.2:3000/"

    private val penyimpananSesi = PenyimpananSesi(context)

    private val klien = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(penyimpananSesi))
        .build()

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(klien)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    private val serviceApiTernak: ServiceApiTernak by lazy {
        retrofit.create(ServiceApiTernak::class.java)
    }

    override val repositoryAuth: RepositoryAuth by lazy {
        JaringanRepositoryAuth(serviceApiTernak, penyimpananSesi)
    }

    override val repositoryTernak: RepositoryTernak by lazy {
        JaringanRepositoryTernak(serviceApiTernak)
    }
}

class AplikasiTernak : Application() {

    lateinit var container: ContainerApp
        private set

    override fun onCreate() {
        super.onCreate()
        container = DefaultContainerApp(this)
    }
}
