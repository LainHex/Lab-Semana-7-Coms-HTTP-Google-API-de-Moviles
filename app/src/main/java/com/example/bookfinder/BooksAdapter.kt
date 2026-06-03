package com.example.bookfinder

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.bookfinder.data.model.BookItem

class BooksAdapter(private val onClick: (BookItem) -> Unit) :
    ListAdapter<BookItem, BooksAdapter.BookViewHolder>(BookDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)
        return BookViewHolder(view, onClick)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class BookViewHolder(itemView: View, val onClick: (BookItem) -> Unit) :
        RecyclerView.ViewHolder(itemView) {
        private val ivCover: ImageView = itemView.findViewById(R.id.ivCover)
        private val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        private val tvAuthor: TextView = itemView.findViewById(R.id.tvAuthor)
        private val tvDate: TextView = itemView.findViewById(R.id.tvDate)

        fun bind(book: BookItem) {
            tvTitle.text = book.volumeInfo.title ?: "Sin título"
            tvAuthor.text = book.volumeInfo.authors?.joinToString(", ") ?: "Autor desconocido"
            tvDate.text = book.volumeInfo.publishedDate ?: "Sin fecha"
            
            val url = book.volumeInfo.imageLinks?.thumbnail?.replace("http://", "https://")
            Glide.with(itemView.context)
                .load(url)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(ivCover)

            itemView.setOnClickListener { onClick(book) }
        }
    }

    class BookDiffCallback : DiffUtil.ItemCallback<BookItem>() {
        override fun areItemsTheSame(oldItem: BookItem, newItem: BookItem): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: BookItem, newItem: BookItem): Boolean = oldItem == newItem
    }
}
