package com.example.rickandmorty.data

import com.example.rickandmorty.model.CharacterDto
import com.example.rickandmorty.model.CharacterResponse
import com.example.rickandmorty.network.RickAndMortyApiService

interface CharacterRepository {
    suspend fun getCharactersPage(page: Int): CharacterResponse
    suspend fun getCharacterDetails(id: Int): CharacterDto
}

class NetworkCharacterRepository(
    private val apiService: RickAndMortyApiService
) : CharacterRepository {
    override suspend fun getCharactersPage(page: Int): CharacterResponse =
        apiService.getCharacters(page)

    override suspend fun getCharacterDetails(id: Int): CharacterDto =
        apiService.getCharacterById(id)
}
