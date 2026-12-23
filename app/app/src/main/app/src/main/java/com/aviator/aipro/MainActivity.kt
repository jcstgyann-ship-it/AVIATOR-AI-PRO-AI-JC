
package com.aviator.aipro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 40, 24, 40)
            setBackgroundColor(Color.rgb(8, 10, 22))
        }

        val title = TextView(this).apply {
            text = "AVIATOR AI PRO AI"
            textSize = 27f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "ANALYSE • ESTIMATION • PERFORMANCE"
            textSize = 11f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val collect = TextView(this).apply {
            text = "COLLECTE\n1.24x\nDerniers résultats"
            textSize = 22f
            setTextColor(Color.rgb(255, 65, 75))
            gravity = Gravity.CENTER
            setPadding(20, 50, 20, 50)
        }

        val estimate = TextView(this).apply {
            text = "ESTIMATION\n2.18x\nCoefficient estimé"
            textSize = 22f
            setTextColor(Color.rgb(40, 150, 255))
            gravity = Gravity.CENTER
            setPadding(20, 50, 20, 50)
        }

        val status = TextView(this).apply {
            text = "État du système\nPrêt à analyser les données"
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(15, 35, 15, 35)
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(collect)
        root.addView(estimate)
        root.addView(status)

        setContentView(root)
    }
}
