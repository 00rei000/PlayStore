package com.example.playstore

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.playstore.adapter.RowAdapter
import com.example.playstore.model.AppItem
import com.example.playstore.model.AppRow
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var rvRows: RecyclerView
    private lateinit var toolbar: MaterialToolbar

    // new views
    private lateinit var ivNotify: ImageView
    private lateinit var notifyBadge: TextView
    private lateinit var ivProfile: ImageView
    private lateinit var bottomNavigation: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // bind new views
        ivNotify = findViewById<ImageView>(R.id.iv_notify)
        notifyBadge = findViewById<TextView>(R.id.notify_badge)
        ivProfile = findViewById<ImageView>(R.id.iv_profile)
        bottomNavigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // example badge count handling
        val badgeCount = getBadgeCount() // replace with real data
        if (badgeCount <= 0) notifyBadge.visibility = View.GONE else {
            notifyBadge.visibility = View.VISIBLE
            notifyBadge.text = badgeCount.toString()
        }

        ivNotify.setOnClickListener {
            Toast.makeText(this, "Notifications clicked", Toast.LENGTH_SHORT).show()
            // Clear badge for demo
            notifyBadge.visibility = View.GONE
        }

        ivProfile.setOnClickListener {
            Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show()
        }

        rvRows = findViewById<RecyclerView>(R.id.rvRows)
        rvRows.layoutManager = LinearLayoutManager(this)

        rvRows.adapter = RowAdapter(createDummyData())

        // bottom nav setup
        bottomNavigation.selectedItemId = R.id.navigation_apps
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_games -> {
                    Toast.makeText(this, "Games selected", Toast.LENGTH_SHORT).show()
                    // Replace content if needed
                    true
                }
                R.id.navigation_apps -> {
                    // show apps list
                    rvRows.adapter = RowAdapter(createDummyData())
                    true
                }
                R.id.navigation_search -> {
                    Toast.makeText(this, "Search selected", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.navigation_books -> {
                    Toast.makeText(this, "Books selected", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
    }

    private fun createDummyData(): List<AppRow> {
        val suggestedApps = listOf(
            AppItem(
                name = "Mech Assemble: Zombie Swarm",
                category = "Action · Role Playing · Roguelike",
                rating = 4.8f,
                sizeMb = 624
            ),
            AppItem(
                name = "MU: Hồng Hỏa Đao",
                category = "Role Playing",
                rating = 4.8f,
                sizeMb = 339
            ),
            AppItem(
                name = "War Inc: Rising",
                category = "Strategy · Tower defense",
                rating = 4.9f,
                sizeMb = 231
            )
        )

        val recommendedApps = listOf(
            AppItem("Suno", "Music & Audio", 4.6f, 120),
            AppItem("Claude by ...", "Productivity", 4.7f, 80),
            AppItem("DramaBox", "Entertainment", 4.5f, 95),
            AppItem("Another app", "Tools", 4.2f, 50)
        )

        return listOf(
            AppRow(
                title = "Sponsored · Suggested for you",
                apps = suggestedApps,
                layoutType = AppRow.LayoutType.VERTICAL_LIST
            ),
            AppRow(
                title = "Recommended for you",
                apps = recommendedApps,
                layoutType = AppRow.LayoutType.HORIZONTAL_STRIP
            )
        )
    }

    // helper for badge count (mocked)
    private fun getBadgeCount(): Int {
        // read from SharedPreferences so the value isn't a compile-time constant
        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        return prefs.getInt("badge_count", 1)
    }
}
