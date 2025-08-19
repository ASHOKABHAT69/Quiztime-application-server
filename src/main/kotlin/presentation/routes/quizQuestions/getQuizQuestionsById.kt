package com.example.presentation.routes.quizQuestions

import com.example.domain.model.QuizQuestions
import com.example.domain.repository.QuizQuestionRepositoryInterface
import io.ktor.http.HttpStatusCode
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Routing.getQuizQuestionsById(
    repositoryInterface: QuizQuestionRepositoryInterface
){
    get(path = "/quiz/questions/{questionId}"){
        val id = call.parameters["questionId"]
        if (id.isNullOrBlank()){
            call.respond(
                message = "Question ID needed",
                status = HttpStatusCode.BadRequest
            )
            return@get
        }
        val question : QuizQuestions? =repositoryInterface.getQuizQuestionById(id)
        if (question!=null){
            call.respond(
                message = question,
                status = HttpStatusCode.OK
            )
        }
        else{
            call.respond(
                message = "No Quiz Question",
                status = HttpStatusCode.NotFound
            )
        }
    }
}