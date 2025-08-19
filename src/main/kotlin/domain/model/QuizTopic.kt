package com.example.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class QuizTopic(
    val id : String?=null,
    val imageUrl : String,
    val name : String,
    val code : Int
)
