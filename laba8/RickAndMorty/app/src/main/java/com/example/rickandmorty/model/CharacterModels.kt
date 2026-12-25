package com.example.rickandmorty.model

data class CharacterResponse(
    val info: PageInfo,
    val results: List<CharacterDto>
)

data class PageInfo(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
)

data class CharacterDto(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val gender: String,
    val location: NamedRef,
    val image: String,
    val episode: List<String>
)

data class NamedRef(
    val name: String
)
