package com.abc.dogexplorer_hict202141.data.network

import com.abc.dogexplorer_hict202141.data.model.DogApiResponse
import retrofit2.http.GET

interface ApiService {
    @GET("breeds/image/random/10")
    suspend fun getRandomDogImages(): DogApiResponse
}