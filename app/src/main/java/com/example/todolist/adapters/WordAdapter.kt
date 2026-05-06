package com.example.todolist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.todolist.R
import com.example.todolist.models.Word
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class WordAdapter(
    private var wordList: List<Word>,
    private val onItemClick: (Word) -> Unit
) : RecyclerView.Adapter<WordAdapter.WordViewHolder>() {

    class WordViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvWordTitle: TextView = itemView.findViewById(R.id.tvWordTitle)
        val tvWordMeaning: TextView = itemView.findViewById(R.id.tvWordMeaning)
        val tvWordDate: TextView = itemView.findViewById(R.id.tvWordDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WordViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.word_item, parent, false)

        return WordViewHolder(view)
    }

    override fun onBindViewHolder(holder: WordViewHolder, position: Int) {
        val word = wordList[position]

        holder.tvWordTitle.text = word.title
        holder.tvWordMeaning.text = word.meaning

        val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        holder.tvWordDate.text = dateFormat.format(Date(word.createdAt))

        holder.itemView.setOnClickListener {
            onItemClick(word)
        }
    }

    override fun getItemCount(): Int {
        return wordList.size
    }

    fun updateData(newList: List<Word>) {
        wordList = newList
        notifyDataSetChanged()
    }
}