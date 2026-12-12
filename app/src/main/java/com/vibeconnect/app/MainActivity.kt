
package com.vibeconnect.app

import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val purple = Color.rgb(112, 76, 230)
    private val dark = Color.rgb(35, 32, 52)
    private val grey = Color.rgb(125, 123, 140)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.WHITE
        window.navigationBarColor = Color.WHITE
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or
            View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR

        setContentView(createScreen())
    }

    private fun createScreen(): View {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.WHITE)
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(14))
        }

        val heading = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        heading.addView(makeText(
            "VibeConnect", 25f, purple, true
        ))

        heading.addView(makeText(
            "Your world. Your people.", 12f, grey
        ))

        header.addView(
            heading,
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        header.addView(avatar("VC", purple))
        root.addView(header)

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(8), dp(16), dp(20))
        }

        content.addView(makeText(
            "Stories", 19f, dark, true
        ))

        val stories = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, dp(12), 0, dp(18))
        }

        val names = listOf(
            "You", "Alex", "Sara", "John", "Priya"
        )

        val colors = listOf(
            purple,
            Color.rgb(230, 105, 140),
            Color.rgb(60, 165, 150),
            Color.rgb(230, 160, 65),
            Color.rgb(90, 130, 220)
        )

        for (i in names.indices) {
            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(dp(8), 0, dp(8), 0)
            }

            item.addView(avatar(names[i].take(1), colors[i]))
            item.addView(makeText(names[i], 12f, dark))
            stories.addView(item)
        }

        content.addView(stories)

        content.addView(makeText(
            "Discover Posts", 19f, dark, true
        ))

        content.addView(makePost(
            "Alex Morgan",
            "A beautiful day to connect with the world! 🌍",
            "AM",
            Color.rgb(230, 105, 140)
        ))

        content.addView(makePost(
            "Sara Khan",
            "Stay positive, spread happiness and enjoy life! ✨",
            "SK",
            Color.rgb(60, 165, 150)
        ))

        scroll.addView(content)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(-1, 0, 1f)
        )

        val bottom = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, dp(12), 0, dp(12))
            setBackgroundColor(Color.WHITE)
        }

        val tabs = listOf(
            "⌂\nHome",
            "⌕\nExplore",
            "＋\nPost",
            "♡\nActivity",
            "♙\nProfile"
        )

        for (tab in tabs) {
            val item = makeText(
                tab, 13f,
                if (tab.startsWith("⌂")) purple else grey,
                true
            )

            item.gravity = Gravity.CENTER

            bottom.addView(
                item,
                LinearLayout.LayoutParams(0, -2, 1f)
            )
        }

        root.addView(bottom)

        return root
    }

    private fun makePost(
        name: String,
        message: String,
        initials: String,
        color: Int
    ): LinearLayout {

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), dp(14), dp(14), dp(14))
            background = rounded(Color.WHITE, 18)
            elevation = dp(2).toFloat()
        }

        val params = LinearLayout.LayoutParams(-1, -2)
        params.setMargins(0, dp(12), 0, dp(12))
        card.layoutParams = params

        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        top.addView(avatar(initials, color))

        val user = makeText(name, 15f, dark, true)

        top.addView(
            user,
            LinearLayout.LayoutParams(0, -2, 1f).apply {
                leftMargin = dp(10)
            }
        )

        val follow = makeText("Follow", 13f, purple, true)

        follow.setOnClickListener {
            follow.text =
                if (follow.text == "Follow") "Following"
                else "Follow"
        }

        top.addView(follow)
        card.addView(top)

        val postText = makeText(message, 15f, dark)
        postText.setPadding(0, dp(16), 0, dp(14))
        card.addView(postText)

        val imagePlaceholder = TextView(this).apply {
            text = "✨ Your moments, your world ✨"
            textSize = 17f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            background = rounded(purple, 16)
        }

        card.addView(
            imagePlaceholder,
            LinearLayout.LayoutParams(-1, dp(175))
        )

        val actions = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, dp(14), 0, 0)
        }

        val like = makeText("♡ Like", 14f, dark, true)

        like.setOnClickListener {
            like.text =
                if (like.text == "♡ Like") "♥ Liked"
                else "♡ Like"

            like.setTextColor(
                if (like.text == "♥ Liked") Color.RED else dark
            )
        }

        val comment = makeText("  ◯ Comment", 14f, dark)
        val share = makeText("  ↗ Share", 14f, dark)

        actions.addView(like)
        actions.addView(comment)
        actions.addView(share)

        card.addView(actions)

        return card
    }

    private fun avatar(
        initials: String,
        color: Int
    ): TextView {
        return TextView(this).apply {
            text = initials
            textSize = 15f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER

            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(color)
            }

            layoutParams = LinearLayout.LayoutParams(
                dp(44), dp(44)
            )
        }
    }

    private fun makeText(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)

            if (bold) {
                typeface = Typeface.DEFAULT_BOLD
            }
        }
    }

    private fun rounded(
        color: Int,
        radius: Int
    ): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }
}
