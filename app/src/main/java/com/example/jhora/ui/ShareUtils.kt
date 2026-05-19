package com.example.jhora.ui

import android.content.Context
import android.content.Intent
import android.widget.Toast
import com.example.jhora.R

object ShareUtils {
    fun shareList(context: Context, text: String) {
        try {
            val sendIntent: Intent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, text)
                type = "text/plain"
            }

            val shareIntent = Intent.createChooser(sendIntent, context.getString(R.string.share_jhora_list_title))
            context.startActivity(shareIntent)
        } catch (e: Exception) {
            Toast.makeText(context, context.getString(R.string.could_not_share_list_error), Toast.LENGTH_SHORT).show()
        }
    }
}