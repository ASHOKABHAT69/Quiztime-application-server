package com.example.presentation.routes.quizQuestions
import com.example.domain.repository.QuizQuestionRepositoryInterface
import io.ktor.http.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Routing.getAllQuizQuestions(
    repositoryInterface: QuizQuestionRepositoryInterface
) {
    get(path = "/quiz/questions"){
        val topicCode= call.queryParameters["topicCode"]?.toIntOrNull()
        val limit = call.queryParameters["limit"]?.toIntOrNull()
        val filteredList=repositoryInterface.getAllQuizQuestions(topicCode, limit)

        if (filteredList.isEmpty()) {
                call.respond(
                    message = "NO QUIZ QUESTIONS DISPLAY",
                    status = HttpStatusCode.NotFound
                )
        } else {
                call.respond(filteredList)
        }
    }
}