package com.example.presentation.routes.quizQuestions

import com.example.domain.repository.QuizQuestionRepositoryInterface
import io.ktor.http.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Routing.deleteQuizQuestions(
    repositoryInterface: QuizQuestionRepositoryInterface
) {
    delete(path = "/quiz/questions/{questionId}"){
        val id = call.parameters["questionId"]
        if (id.isNullOrBlank()){
            call.respond(HttpStatusCode.BadRequest)
            return@delete
        }
        val deletion=repositoryInterface.deleteQuizQuestionById(id)
        if (deletion){ //Boolean
            call.respond(HttpStatusCode.NoContent)
        }
        else
            call.respond(
                message = "No Quiz Question to delete",
                status = HttpStatusCode.NotFound
            )
    }
}
