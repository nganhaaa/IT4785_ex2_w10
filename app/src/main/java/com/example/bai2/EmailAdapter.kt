package com.example.bai2

import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EmailAdapter(private val emails: List<Email>) :
    RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    class EmailViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val senderInitial: TextView = itemView.findViewById(R.id.tvInitial)
        val sender: TextView = itemView.findViewById(R.id.tvEmailSender)
        val subject: TextView = itemView.findViewById(R.id.tvEmailSubject)
        val preview: TextView = itemView.findViewById(R.id.tvEmailPreview)
        val timestamp: TextView = itemView.findViewById(R.id.tvTime)
        val star: ImageView = itemView.findViewById(R.id.ivFavorite)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_email_row, parent, false)
        return EmailViewHolder(view)
    }

    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        val email = emails[position]

        // Gán dữ liệu
        holder.sender.text = email.sender
        holder.subject.text = email.subject
        holder.preview.text = email.preview
        holder.timestamp.text = email.timestamp
        holder.senderInitial.text = email.sender.first().uppercaseChar().toString()

        // Cập nhật màu nền cho chữ cái
        holder.senderInitial.background.setTint(email.color)

        // Cập nhật kiểu chữ dựa trên trạng thái đọc
        if (!email.isRead) {
            holder.sender.setTypeface(null, Typeface.BOLD)
            holder.subject.setTypeface(null, Typeface.BOLD)
        } else {
            holder.sender.setTypeface(null, Typeface.NORMAL)
            holder.subject.setTypeface(null, Typeface.NORMAL)
        }

        // Cập nhật icon ngôi sao
        holder.star.setImageResource(
            if (email.isStarred) R.drawable.ic_star_filled
            else R.drawable.ic_star_border
        )

        // Xử lý click vào ngôi sao
        holder.star.setOnClickListener {
            email.isStarred = !email.isStarred
            notifyItemChanged(position)
        }

        // Click vào email để đánh dấu đã đọc
        holder.itemView.setOnClickListener {
            if (!email.isRead) {
                email.isRead = true
                notifyItemChanged(position)
            }
        }
    }

    override fun getItemCount() = emails.size
}
