package com.example.developertoolkit

import android.graphics.Color
import android.graphics.Typeface
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import android.view.Gravity

class MainActivity : AppCompatActivity() {

    private val notesList = mutableListOf<String>()
    private val linksList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Setup the Root ScrollView
        val scrollView = ScrollView(this).apply {
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
            isFillViewport = true // Forces child to fill screen
        }

        // 2. Setup the Main Container
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 50, 50, 50)
            setBackgroundColor(Color.WHITE) // Ensure it's not transparent
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }
        scrollView.addView(container)

        // --- SECTION 1: DEVICE INFO ---
        container.addView(createHeader("Device Information"))
        val tvDeviceInfo = TextView(this).apply {
            text = "Model: ${Build.MODEL}\nAndroid: ${Build.VERSION.RELEASE}\nSDK: ${Build.VERSION.SDK_INT}"
            setBackgroundColor(Color.parseColor("#EEEEEE"))
            setTextColor(Color.BLACK)
            setPadding(30, 30, 30, 30)
        }
        container.addView(tvDeviceInfo)

        // --- SECTION 2: NOTES ---
        container.addView(createHeader("Developer Notes"))
        val etNote = EditText(this).apply { hint = "Enter note..." }
        val btnNote = Button(this).apply { text = "Save Note" }
        val lvNotes = ListView(this).apply {
            // LISTVIEWS NEED A FIXED HEIGHT INSIDE SCROLLVIEWS
            layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 400)
        }
        val notesAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, notesList)
        lvNotes.adapter = notesAdapter

        btnNote.setOnClickListener {
            if (etNote.text.isNotEmpty()) {
                notesList.add(etNote.text.toString())
                notesAdapter.notifyDataSetChanged()
                etNote.text.clear()
            }
        }
        container.addView(etNote)
        container.addView(btnNote)
        container.addView(lvNotes)

        // --- SECTION 3: LINKS ---
        container.addView(createHeader("Developer Links"))
        val etLink = EditText(this).apply { hint = "Paste Link URL here..." }
        val btnLink = Button(this).apply { text = "Save Link" }
        val lvLinks = ListView(this).apply {
            layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 400)
        }
        val linksAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, linksList)
        lvLinks.adapter = linksAdapter

        btnLink.setOnClickListener {
            if (etLink.text.isNotEmpty()) {
                linksList.add(etLink.text.toString())
                linksAdapter.notifyDataSetChanged()
                etLink.text.clear()
            }
        }
        container.addView(etLink)
        container.addView(btnLink)
        container.addView(lvLinks)

        // 3. SET THE CONTENT VIEW AT THE VERY END
        setContentView(scrollView)
    }

    private fun createHeader(title: String) = TextView(this).apply {
        text = title
        textSize = 22f
        setTextColor(Color.BLUE)
        setTypeface(null, Typeface.BOLD)
        setPadding(0, 40, 0, 10)
    }
}