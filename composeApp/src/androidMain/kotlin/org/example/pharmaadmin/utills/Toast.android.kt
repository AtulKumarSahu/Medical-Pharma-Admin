package org.example.pharmaadmin.utills

import android.content.Context
import android.widget.Toast


lateinit var appContext: Context

fun initToast(context: Context) {
    appContext = context.applicationContext
}
actual fun showToast(message: String) {
    val context = appContext
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}






