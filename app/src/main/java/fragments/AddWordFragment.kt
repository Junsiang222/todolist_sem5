package com.example.todolist.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.todolist.R
import com.example.todolist.database.WordDatabase
import com.example.todolist.models.Word
import kotlinx.coroutines.launch

class AddWordFragment : Fragment(R.layout.add_word_fragment) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etTitle = view.findViewById<EditText>(R.id.etTitle)
        val etMeaning = view.findViewById<EditText>(R.id.etMeaning)
        val etSynonyms = view.findViewById<EditText>(R.id.etSynonyms)
        val etDetails = view.findViewById<EditText>(R.id.etDetails)
        val btnAddWord = view.findViewById<Button>(R.id.btnAddWord)

        val database = WordDatabase.getDatabase(requireContext())
        val wordDao = database.wordDao()

        btnAddWord.setOnClickListener {
            val title = etTitle.text.toString()
            val meaning = etMeaning.text.toString()
            val synonyms = etSynonyms.text.toString()
            val details = etDetails.text.toString()

            if (title.isEmpty() || meaning.isEmpty() || details.isEmpty()) {
                Toast.makeText(
                    requireContext(),
                    "Please fill in title, meaning and details",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                lifecycleScope.launch {
                    val word = Word(
                        title = title,
                        meaning = meaning,
                        synonyms = synonyms,
                        details = details
                    )

                    wordDao.insertWord(word)

                    Toast.makeText(
                        requireContext(),
                        "Word added",
                        Toast.LENGTH_SHORT
                    ).show()

                    requireActivity().supportFragmentManager.popBackStack()
                }
            }
        }
    }
}