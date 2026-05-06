package com.example.todolist

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.todolist.database.WordDatabase
import kotlinx.coroutines.launch

class WordDetailActivity : AppCompatActivity() {

    private var wordId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.word_detail_fragment)

        val btnDone = findViewById<Button>(R.id.btnDone)
        val btnUpdate = findViewById<Button>(R.id.btnUpdate)
        val btnDelete = findViewById<Button>(R.id.btnDelete)

        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tvMeaning = findViewById<TextView>(R.id.tvMeaning)
        val tvSynonyms = findViewById<TextView>(R.id.tvSynonyms)
        val tvDetails = findViewById<TextView>(R.id.tvDetails)

        wordId = intent.getIntExtra("id", -1)

        val title = intent.getStringExtra("title") ?: ""
        val meaning = intent.getStringExtra("meaning") ?: ""
        val synonyms = intent.getStringExtra("synonyms") ?: ""
        val details = intent.getStringExtra("details") ?: ""

        tvTitle.text = title
        tvMeaning.text = meaning
        tvSynonyms.text = synonyms
        tvDetails.text = details

        val database = WordDatabase.getDatabase(this)
        val wordDao = database.wordDao()

        btnDone.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Are you sure?")
                .setMessage("Do you want to move this word to completed list?")
                .setPositiveButton("Yes") { _, _ ->
                    lifecycleScope.launch {
                        wordDao.markAsCompleted(wordId)

                        Toast.makeText(
                            this@WordDetailActivity,
                            "Moved to completed list",
                            Toast.LENGTH_SHORT
                        ).show()

                        finish()
                    }
                }
                .setNegativeButton("No", null)
                .show()
        }

        btnUpdate.setOnClickListener {
            val intent = Intent(this, UpdateWordActivity::class.java)

            intent.putExtra("id", wordId)
            intent.putExtra("title", title)
            intent.putExtra("meaning", meaning)
            intent.putExtra("synonyms", synonyms)
            intent.putExtra("details", details)

            startActivity(intent)

            // 关掉旧的 detail page
            finish()
        }

        btnDelete.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Are you sure?")
                .setMessage("You want to delete this word?\nAction can not be undone.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Delete") { _, _ ->
                    lifecycleScope.launch {
                        wordDao.deleteWordById(wordId)

                        Toast.makeText(
                            this@WordDetailActivity,
                            "Deleted",
                            Toast.LENGTH_SHORT
                        ).show()

                        // Delete 后回主页
                        finish()
                    }
                }
                .show()
        }
    }
}