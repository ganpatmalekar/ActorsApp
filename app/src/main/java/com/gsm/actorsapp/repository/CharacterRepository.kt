package com.gsm.actorsapp.repository

import com.gsm.actorsapp.retrofit.Character
import com.gsm.actorsapp.retrofit.CharacterApi

class CharacterRepository(private val characterApi: CharacterApi) {
    /**
     * Repository can gather  data from different data source
     * (different REST APIs, cache, local database storage)
     * and it provides this data to the rest of the app.
     */

    suspend fun getCharacters(): List<Character> {
        return characterApi.getCharacters()
    }

}