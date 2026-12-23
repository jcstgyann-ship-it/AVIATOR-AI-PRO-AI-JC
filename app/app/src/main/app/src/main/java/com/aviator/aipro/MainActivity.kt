
package com.aviator.aipro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.animation.ObjectAnimator
import android.animation.AnimatorSet
import android.view.Gravity
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private fun circle(
        color: Int,
        label: String,
        value: String
    ): TextView {

        val view = TextView(this).apply {
            text = "$label\n\n$value\n\nAnalyse des données"
            textSize = 19f
            gravity = Gravity.CENTER
            setTextColor(color)
            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(Color.rgb(13, 17, 32))
                setStroke(5, color)
            }
        }

        val pulse = AnimatorSet().apply {
            playTogether(
                ObjectAnimator.ofFloat(view, View.SCALE_X, 1f, 1.06f, 1f),
                ObjectAnimator.ofFloat(view, View.SCALE_Y, 1f, 1.06f, 1f),
                ObjectAnimator.ofFloat(view, View.ALPHA, 1f, 0.75f, 1f)
            )
            duration = 1800
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }

        return view
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(5, 7, 18)
        window.navigationBarColor = Color.BLACK

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(16, 25, 16, 25)
            setBackgroundColor(Color.rgb(5, 7, 18))
        }

        val title = TextView(this).apply {
            text = "✈ AVIATOR AI PRO AI"
            textSize = 25f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
        }

        val subtitle = TextView(this).apply {
            text = "ANALYSE • ESTIMATION • PERFORMANCE"
            textSize = 11f
            gravity = Gravity.CENTER
            setTextColor(Color.LTGRAY)
        }

        val red = circle(
            Color.rgb(255, 55, 65),
            "COLLECTE",
            "1.24x"
        )

        val blue = circle(
            Color.rgb(40, 145, 255),
            "ESTIMATION",
            "2.18x"
        )

        val params = LinearLayout.LayoutParams(
            230, 230
        ).apply {
            gravity = Gravity.CENTER
            topMargin = 25
            bottomMargin = 10
        }

        val status = TextView(this).apply {
            text = "● ÉTAT DU SYSTÈME\n\nPrêt à analyser les données"
            textSize = 15f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setPadding(10, 30, 10, 30)
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(red, params)
        root.addView(blue, params)
        root.addView(status)

        setContentView(root)
    }
}

