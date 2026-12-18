package com.nextgen.roleplay

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(9, 14, 18)
    private val panel = Color.rgb(18, 28, 36)
    private val blue = Color.rgb(0, 126, 232)
    private lateinit var hostInput: EditText
    private lateinit var portInput: EditText
    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        window.decorView.systemUiVisibility = 0
        buildScreen()
    }

    private fun buildScreen() {
        val scroll = ScrollView(this).apply { setBackgroundColor(bg) }
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(28), dp(22), dp(28))
        }
        scroll.addView(page)

        val brand = TextView(this).apply {
            text = "N  NEXTGEN"
            textSize = 27f
            setTextColor(Color.WHITE)
            typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
        }
        page.addView(brand)
        page.addView(label("ROLEPLAY  /  ANDROID GAME CLIENT", 11f, Color.LTGRAY))
        page.addView(space(24))

        val hero = card()
        hero.addView(label("YOUR WORLD. YOUR ROLE.", 12f, Color.rgb(93, 184, 255)))
        hero.addView(label("Welcome to NEXTGEN.", 25f, Color.WHITE, true))
        hero.addView(label(
            "Android client foundation • English interface • Build 0.1.0",
            12f, Color.LTGRAY
        ))
        page.addView(hero)
        page.addView(space(18))

        page.addView(label("SERVER CONNECTION", 12f, Color.rgb(130, 157, 174), true))
        val serverCard = card()
        serverCard.addView(label("NEXTGEN ROLEPLAY", 18f, Color.WHITE, true))
        serverCard.addView(label("Enter the server address supplied by the project owner.", 12f, Color.LTGRAY))
        hostInput = EditText(this).apply {
            hint = "Server address (hostname or IP)"
            setSingleLine(true)
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            setPadding(dp(12), dp(10), dp(12), dp(10))
            setBackgroundColor(Color.rgb(8, 15, 20))
        }
        portInput = EditText(this).apply {
            hint = "Port"
            setSingleLine(true)
            inputType = android.text.InputType.TYPE_CLASS_NUMBER
            setText("22003")
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            setPadding(dp(12), dp(10), dp(12), dp(10))
            setBackgroundColor(Color.rgb(8, 15, 20))
        }
        serverCard.addView(hostInput, matchWrap())
        serverCard.addView(space(9))
        serverCard.addView(portInput, matchWrap())
        page.addView(serverCard)
        page.addView(space(18))

        page.addView(label("CLIENT STATUS", 12f, Color.rgb(130, 157, 174), true))
        val statusCard = card()
        statusText = label(
            "GAME ENGINE: NOT CONNECTED\n\n" +
            "This milestone is the NEXTGEN Android shell. A compatible game engine " +
            "and server handshake still need to be integrated and tested.",
            13f, Color.LTGRAY
        )
        statusCard.addView(statusText)
        page.addView(statusCard)
        page.addView(space(18))

        val launch = Button(this).apply {
            text = "CHECK GAME CLIENT"
            isAllCaps = false
            setTextColor(Color.WHITE)
            setBackgroundColor(blue)
            setOnClickListener { checkClientFoundation() }
        }
        page.addView(launch, matchWrap(50))
        page.addView(space(10))

        val note = label(
            "Milestone 1: Android app shell. No game files are bundled, no server is contacted, " +
            "and no GTA assets are included. The game-client adapter is intentionally a stub.",
            11f, Color.rgb(151, 166, 175)
        )
        page.addView(note)
        page.addView(space(22))
        page.addView(label("NEXTGEN ROLEPLAY  •  ENGLISH", 10f, Color.rgb(92, 111, 122)))
        setContentView(scroll)
    }

    private fun checkClientFoundation() {
        statusText.text =
            "GAME ENGINE: NOT INTEGRATED\n\n" +
            "The Android app shell is running. The next engineering task is to integrate " +
            "a legally usable MTA-compatible Android engine and verify its protocol against " +
            "the selected PC server. No connection has been attempted."
        Toast.makeText(this, "Android shell check complete. Game engine integration is next.", Toast.LENGTH_LONG).show()
    }

    private fun card(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(16), dp(16), dp(16), dp(16))
        setBackgroundColor(panel)
    }

    private fun label(textValue: String, size: Float, color: Int, bold: Boolean = false) =
        TextView(this).apply {
            text = textValue
            textSize = size
            setTextColor(color)
            if (bold) typeface = Typeface.DEFAULT_BOLD
            setPadding(0, dp(4), 0, dp(4))
        }

    private fun space(height: Int) = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, dp(height))
    }

    private fun matchWrap(height: Int = LinearLayout.LayoutParams.WRAP_CONTENT) =
        LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, if (height == LinearLayout.LayoutParams.WRAP_CONTENT) height else dp(height))

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
