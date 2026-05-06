package com.example.todolist.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.todolist.R

class UpdateWordFragment : Fragment(R.layout.update_word_fragment) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etTitle = view.findViewById<EditText>(R.id.etTitle)
        val etMeaning = view.findViewById<EditText>(R.id.etMeaning)
        val etSynonyms = view.findViewById<EditText>(R.id.etSynonyms)
        val etDetails = view.findViewById<EditText>(R.id.etDetails)
        val btnUpdateWord = view.findViewById<Button>(R.id.btnUpdateWord)

        btnUpdateWord.setOnClickListener {
            val title = etTitle.text.toString()
            val meaning = etMeaning.text.toString()
            val Synonyms = etSynonyms.text.toString()
            val details = etDetails.text.toString()

            if (title.isEmpty() || meaning.isEmpty() || details.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill in all required fields", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Word updated", Toast.LENGTH_SHORT).show()

                // 之后接 Room Database 才真正 update
                // viewModel.update(...)
            }
        }
    }
}