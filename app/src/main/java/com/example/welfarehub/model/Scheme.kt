package com.example.welfareassist.model

data class Scheme(
    val name: String,
    val minAge: Int,
    val maxAge: Int,
    val incomeLimit: Int,
    val state: String,
    val description: String
)