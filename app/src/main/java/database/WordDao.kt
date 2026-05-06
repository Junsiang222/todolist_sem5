package com.example.todolist.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.todolist.models.Word
import kotlinx.coroutines.flow.Flow

@Dao
interface WordDao {

    @Insert
    suspend fun insertWord(word: Word)

    @Update
    suspend fun updateWord(word: Word)

    @Delete
    suspend fun deleteWord(word: Word)

    @Query("SELECT * FROM words WHERE isCompleted = 0 ORDER BY id DESC")
    fun getNewWords(): Flow<List<Word>>

    @Query("SELECT * FROM words WHERE isCompleted = 1 ORDER BY id DESC")
    fun getCompletedWords(): Flow<List<Word>>

    @Query("SELECT * FROM words WHERE id = :wordId")
    suspend fun getWordById(wordId: Int): Word?

    @Query("UPDATE words SET isCompleted = 1 WHERE id = :wordId")
    suspend fun markAsCompleted(wordId: Int)

    @Query("DELETE FROM words WHERE id = :wordId")
    suspend fun deleteWordById(wordId: Int)

    @Query("UPDATE words SET title = :title, meaning = :meaning, synonyms = :synonyms, details = :details WHERE id = :wordId")
    suspend fun updateWordById(
        wordId: Int,
        title: String,
        meaning: String,
        synonyms: String,
        details: String
    )
}