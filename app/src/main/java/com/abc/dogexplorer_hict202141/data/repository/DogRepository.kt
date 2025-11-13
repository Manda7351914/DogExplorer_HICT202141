package com.abc.dogexplorer_hict202141.data.repository

import com.abc.dogexplorer_hict202141.data.network.ApiService

class DogRepository(private val apiService: ApiService) {
    suspend fun getRandomDogImages() = apiService.getRandomDogImages()
}