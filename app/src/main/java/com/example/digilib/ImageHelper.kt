package com.example.digilib

import android.content.Context
import android.widget.ImageView

object ImageHelper {

    fun setCover(context: Context, imageView: ImageView, coverName: String) {
        val resId = context.resources.getIdentifier(
            coverName,
            "drawable",
            context.packageName
        )

        if (resId != 0) {
            imageView.setImageResource(resId)
        } else {
            imageView.setImageResource(android.R.drawable.ic_menu_gallery)
        }
    }
}