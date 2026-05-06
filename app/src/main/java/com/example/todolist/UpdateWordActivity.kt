package com.example.todolist

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.todolist.database.WordDatabase
import kotlinx.coroutines.launch

class UpdateWordActivity : AppCompatActivity() {

    private var wordId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.update_word_fragment)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etMeaning = findViewById<EditText>(R.id.etMeaning)
        val etSynonyms = findViewById<EditText>(R.id.etSynonyms)
        val etDetails = findViewById<EditText>(R.id.etDetails)
        val btnUpdateWord = findViewById<Button>(R.id.btnUpdateWord)

        wordId = intent.getIntExtra("id", -1)

        etTitle.setText(intent.getStringExtra("title") ?: "")
        etMeaning.setText(intent.getStringExtra("meaning") ?: "")
        etSynonyms.setText(intent.getStringExtra("synonyms") ?: "")
        etDetails.setText(intent.getStringExtra("details") ?: "")

        val database = WordDatabase.getDatabase(this)
        val wordDao = database.wordDao()

        btnUpdateWord.setOnClickListener {
            val title = etTitle.text.toString()
            val meaning = etMeaning.text.toString()
            val synonyms = etSynonyms.text.toString()
            val details = etDetails.text.toString()

            if (title.isEmpty() || meaning.isEmpty() || details.isEmpty()) {
                Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT).show()
            } else {
                lifecycleScope.launch {
                    wordDao.updateWordById(
                        wordId = wordId,
                        title = title,
                        meaning = meaning,
                        synonyms = synonyms,
                        details = details
                    )

                    Toast.makeText(
                        this@UpdateWordActivity,
                        "Word updated",
                        Toast.LENGTH_SHORT
                    ).show()

                    // Update 后回去 Detail page 检查
                    val intent = Intent(this@UpdateWordActivity, WordDetailActivity::class.java)

                    intent.putExtra("id", wordId)
                    intent.putExtra("title", title)
                    intent.putExtra("meaning", meaning)
                    intent.putExtra("synonyms", synonyms)
                    intent.putExtra("details", details)

                    startActivity(intent)
                    finish()
                }
            }
        }
    }
}