package com.example.bai2

import android.graphics.Color
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Sử dụng layout mới đã chỉnh sửa
        setContentView(R.layout.activity_main)

        // Thiết lập Toolbar
        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.mainToolbar)
        setSupportActionBar(toolbar)

        // Đặt tiêu đề và hiển thị icon menu
        supportActionBar?.title = "Inbox"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setHomeAsUpIndicator(R.drawable.ic_menu)

        // Tìm RecyclerView
        val recyclerView: RecyclerView = findViewById(R.id.emailRecycler)

        // Tạo dữ liệu mẫu
        val emails = createSampleEmails()

        // Tạo Adapter và gán cho RecyclerView
        val adapter = EmailAdapter(emails)
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    // Hàm tạo menu trên toolbar
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    // Xử lý sự kiện khi nhấn vào các item trên toolbar
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                Toast.makeText(this, "Menu icon clicked", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.action_search -> {
                Toast.makeText(this, "Search icon clicked", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    // Tạo danh sách email mẫu
    private fun createSampleEmails(): List<Email> {
        return listOf(
            Email(
                sender = "TechCrunch",
                subject = "Latest Tech News Today",
                preview = "Catch up on the newest tech trends and startups...",
                timestamp = "1:05 PM",
                color = Color.parseColor("#FF5722"), // Deep Orange
                isRead = false,
                isStarred = true
            ),
            Email(
                sender = "Udemy",
                subject = "50% Off on Selected Courses!",
                preview = "Upgrade your skills today with our special discount...",
                timestamp = "12:20 PM",
                color = Color.parseColor("#3F51B5"), // Indigo
                isRead = true,
                isStarred = false
            ),
            Email(
                sender = "Spotify",
                subject = "Your Weekly Discoveries",
                preview = "Check out new songs curated just for you...",
                timestamp = "11:55 AM",
                color = Color.parseColor("#1DB954"), // Spotify Green
                isRead = false,
                isStarred = false
            ),
            Email(
                sender = "Stack Overflow",
                subject = "Top Questions This Week",
                preview = "See which programming questions got the most attention...",
                timestamp = "10:40 AM",
                color = Color.parseColor("#F48024"), // Stack Overflow Orange
                isRead = true,
                isStarred = true
            ),
            Email(
                sender = "NASA",
                subject = "Stunning Space Photos",
                preview = "Explore the latest breathtaking images from space missions...",
                timestamp = "9:15 AM",
                color = Color.parseColor("#0B3D91"), // Space Blue
                isRead = false,
                isStarred = false
            ),
            Email(
                sender = "Medium",
                subject = "AI and Future of Work",
                preview = "Read how AI is shaping careers around the globe...",
                timestamp = "Yesterday",
                color = Color.parseColor("#292929"), // Dark Gray
                isRead = false,
                isStarred = true
            ),
            Email(
                sender = "Amazon",
                subject = "Special Deals Just for You",
                preview = "Don't miss these personalized offers...",
                timestamp = "Yesterday",
                color = Color.parseColor("#FF9900"), // Amazon Orange
                isRead = true,
                isStarred = false
            ),
            Email(
                sender = "Coursera",
                subject = "New Courses Available",
                preview = "Enhance your learning with our newly launched courses...",
                timestamp = "Sep 28",
                color = Color.parseColor("#0056D2"), // Coursera Blue
                isRead = false,
                isStarred = false
            ),
            Email(
                sender = "Reddit",
                subject = "Top Posts from r/programming",
                preview = "Check out trending discussions from the programming subreddit...",
                timestamp = "Sep 27",
                color = Color.parseColor("#FF4500"), // Reddit Orange
                isRead = true,
                isStarred = true
            ),
            Email(
                sender = "CNN",
                subject = "Breaking News Updates",
                preview = "Stay informed with the latest breaking news worldwide...",
                timestamp = "Sep 27",
                color = Color.parseColor("#CC0000"), // CNN Red
                isRead = false,
                isStarred = false
            )
        )
    }

}
