package com.example.arapp

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Drill(
    val id: Int,
    val name: String,
    val description: String,
    val tips: String,
    val imageResourceId: Int
) : Parcelable
