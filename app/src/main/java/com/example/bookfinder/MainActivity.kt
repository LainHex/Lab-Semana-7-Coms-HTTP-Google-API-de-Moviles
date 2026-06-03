package com.example.bookfinder

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.bookfinder.ui.BooksViewModel
import com.example.bookfinder.ui.UiState

class MainActivity : AppCompatActivity() {
    private val viewModel: BooksViewModel by viewModels()
    private lateinit var adapter: BooksAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etQuery = findViewById<EditText>(R.id.etQuery)
        val btnSearch = findViewById<Button>(R.id.btnSearch)
        val rv = findViewById<RecyclerView>(R.id.rvBooks)

        adapter = BooksAdapter { /* onClick */ }
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        btnSearch.setOnClickListener {
            val query = etQuery.text.toString()
            viewModel.search(query)
        }

        viewModel.state.observe(this) { state ->
            when (state) {
                is UiState.Success -> {
                    adapter.submitList(state.books)
                }
                is UiState.Error -> {
                    Toast.makeText(this, state.message, Toast.LENGTH_SHORT).show()
                }
                UiState.Loading -> {
                    // Mostrar un progreso si lo tienes
                }
                UiState.Idle -> {
                    // Estado inicial
                }
            }
        }
    }
}
