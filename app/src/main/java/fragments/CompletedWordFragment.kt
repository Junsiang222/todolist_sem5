package com.example.todolist.fragments

import android.app.AlertDialog
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.RadioButton
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.todolist.R
import com.example.todolist.adapters.WordAdapter
import com.example.todolist.database.WordDatabase
import com.example.todolist.models.Word
import kotlinx.coroutines.launch

class CompletedWordFragment : Fragment(R.layout.completed_word_fragment) {

    private lateinit var wordAdapter: WordAdapter
    private var allWords: List<Word> = emptyList()

    private fun showSortDialog() {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.sort_dialog, null)

        val rbAscending = dialogView.findViewById<RadioButton>(R.id.rbAscending)
        val rbDescending = dialogView.findViewById<RadioButton>(R.id.rbDescending)
        val rbTitle = dialogView.findViewById<RadioButton>(R.id.rbTitle)
        val rbDate = dialogView.findViewById<RadioButton>(R.id.rbDate)
        val btnDoneSort = dialogView.findViewById<Button>(R.id.btnDoneSort)

        val dialog = AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .create()

        btnDoneSort.setOnClickListener {
            val sortedWords = when {
                rbTitle.isChecked && rbAscending.isChecked -> {
                    allWords.sortedBy { it.title.lowercase() }
                }

                rbTitle.isChecked && rbDescending.isChecked -> {
                    allWords.sortedByDescending { it.title.lowercase() }
                }

                rbDate.isChecked && rbAscending.isChecked -> {
                    allWords.sortedBy { it.id }
                }

                rbDate.isChecked && rbDescending.isChecked -> {
                    allWords.sortedByDescending { it.id }
                }

                else -> allWords
            }

            wordAdapter.updateData(sortedWords)
            dialog.dismiss()
        }

        dialog.show()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView: RecyclerView = view.findViewById(R.id.recyclerView)
        val etSearch = view.findViewById<EditText>(R.id.etSearch)
        val btnSort = view.findViewById<ImageButton>(R.id.btnSort)
        val emptyStateLayout = view.findViewById<View>(R.id.emptyStateLayout)

        wordAdapter = WordAdapter(emptyList()) { word ->
            val intent = android.content.Intent(
                requireContext(),
                com.example.todolist.WordDetailActivity::class.java
            )

            intent.putExtra("id", word.id)
            intent.putExtra("title", word.title)
            intent.putExtra("meaning", word.meaning)
            intent.putExtra("synonyms", word.synonyms)
            intent.putExtra("details", word.details)

            startActivity(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = wordAdapter

        val database = WordDatabase.getDatabase(requireContext())
        val wordDao = database.wordDao()

        lifecycleScope.launch {
            wordDao.getCompletedWords().collect { words ->
                allWords = words

                if (words.isEmpty()) {
                    recyclerView.visibility = View.GONE
                    emptyStateLayout.visibility = View.VISIBLE
                } else {
                    recyclerView.visibility = View.VISIBLE
                    emptyStateLayout.visibility = View.GONE
                    wordAdapter.updateData(words)
                }
            }
        }

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val searchText = s.toString()

                val filteredWords = allWords.filter { word ->
                    word.title.contains(searchText, ignoreCase = true) ||
                            word.meaning.contains(searchText, ignoreCase = true) ||
                            word.synonyms.contains(searchText, ignoreCase = true)
                }

                if (filteredWords.isEmpty()) {
                    recyclerView.visibility = View.GONE
                    emptyStateLayout.visibility = View.VISIBLE
                } else {
                    recyclerView.visibility = View.VISIBLE
                    emptyStateLayout.visibility = View.GONE
                    wordAdapter.updateData(filteredWords)
                }
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        btnSort.setOnClickListener {
            showSortDialog()
        }
    }
}