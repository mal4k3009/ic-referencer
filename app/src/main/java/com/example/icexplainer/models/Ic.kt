package com.example.icexplainer.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Ic(
    val id: Int,
    val name: String,
    val shortDescription: String,
    val fullDescription: String,
    val features: List<String>,
    val applications: List<String>,
    val category: String,
    val pinDrawableRes: Int,
    val specifications: Map<String, String>
) : Parcelable

