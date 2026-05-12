package com.sisnom.ui.util

import android.content.Context
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.sisnom.R

object UIHelper {
    
    fun createDashboardCard(
        context: Context,
        title: String,
        buttonText: String,
        onButtonClick: () -> Unit
    ): LinearLayout {
        val card = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(8, 8, 8, 8)
            }
            setPadding(16, 16, 16, 16)
            setBackgroundColor(ContextCompat.getColor(context, R.color.white))
            elevation = 2f
        }

        val titleView = TextView(context).apply {
            text = title
            textSize = 18f
            setTypeface(null, android.graphics.Typeface.BOLD)
            setTextColor(ContextCompat.getColor(context, R.color.text_primary))
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 12
            }
        }

        val button = Button(context).apply {
            text = buttonText
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                56
            )
            setBackgroundColor(ContextCompat.getColor(context, R.color.primary))
            setTextColor(ContextCompat.getColor(context, R.color.white))
            setOnClickListener {
                onButtonClick()
            }
        }

        card.addView(titleView)
        card.addView(button)
        return card
    }

    fun createStyledButton(
        context: Context,
        text: String,
        isPrimary: Boolean = true,
        onClickListener: () -> Unit
    ): Button {
        return Button(context).apply {
            setText(text)
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                44
            ).apply {
                setMargins(0, 8, 0, 8)
            }
            if (isPrimary) {
                setBackgroundColor(ContextCompat.getColor(context, R.color.primary))
                setTextColor(ContextCompat.getColor(context, R.color.white))
            } else {
                setBackgroundColor(ContextCompat.getColor(context, R.color.gray_200))
                setTextColor(ContextCompat.getColor(context, R.color.text_primary))
            }
            setOnClickListener {
                onClickListener()
            }
        }
    }
}
