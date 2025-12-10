package com.isetr.menufragapp.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Singleton pour l'instance Retrofit
 */
object RetrofitInstance {

    // Configuration du port de votre API locale (ex: 8081)
    private const val API_PORT = 8081

    // --- CHOISIR L'ADRESSE EN FONCTION DE VOTRE CIBLE ---
    // 1. Pour l'ÉMULATEUR ANDROID (local development)
    // private const val BASE_URL = "http://10.0.2.2:$API_PORT/"

    // 2. Pour un APPAREIL PHYSIQUE (assurez-vous que l'IP est correcte)
    // private const val LOCAL_IP = "192.168.1.5"
    // private const val BASE_URL = "http://$LOCAL_IP:$API_PORT/"

    // 3. Pour l'API distante (Partie A du TP) - URL MISE À JOUR
    private const val BASE_URL = "https://gestetudiants.onrender.com/"

    /**
     * Client OkHttp avec intercepteur de logs pour le débogage
     */
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    /**
     * Instance Retrofit configurée avec lazy pour éviter les duplications
     */
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    /**
     * Instance de l'API Service
     */
    val api: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}