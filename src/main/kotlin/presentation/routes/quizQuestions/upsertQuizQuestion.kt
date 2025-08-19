package com.example.presentation.routes.quizQuestions

import com.example.domain.model.QuizQuestions
import com.example.domain.repository.QuizQuestionRepositoryInterface
import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Routing.upsertQuizQuestion(
    repositoryInterface: QuizQuestionRepositoryInterface
) {

    post(path = "/quiz/questions"){
        val question=call.receive<QuizQuestions>()
        repositoryInterface.upsertQuizQuestion(question)
        call.respond(
            message = "Quiz question added Succesfully",
            status = HttpStatusCode.Created)
    }
}