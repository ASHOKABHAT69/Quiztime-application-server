package com.example.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class issueReport(
    val id : String? = null,
    val questionId : String,
    val issueType : String,
    val userEmail : String,
    val timeStamp : String
)
