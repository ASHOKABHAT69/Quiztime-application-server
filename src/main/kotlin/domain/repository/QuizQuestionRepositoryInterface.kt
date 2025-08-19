package com.example.domain.repository

import com.example.domain.model.QuizQuestions

interface QuizQuestionRepositoryInterface {
    suspend fun getAllQuizQuestions(topicCode : Int?,limit : Int?) : List<QuizQuestions>
    suspend fun getQuizQuestionById(id : String) : QuizQuestions?
    suspend fun deleteQuizQuestionById(id: String) : Boolean
    suspend fun  upsertQuizQuestion(questions: QuizQuestions)
}