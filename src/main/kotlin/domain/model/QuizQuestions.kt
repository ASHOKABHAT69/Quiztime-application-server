package com.example.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class QuizQuestions(
    val id : String? = null,
    val question : String,
    val correctAnswer : String,
    val incorrectAnswer : List<String>,
    val explanation : String,
    val topicCode : Int
)
