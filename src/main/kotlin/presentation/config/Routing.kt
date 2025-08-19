package com.example.presentation.config
import com.example.data.databse.DatabseFactory
import com.example.data.repository.QuizQuestionInterfaceImplementation
import com.example.domain.repository.QuizQuestionRepositoryInterface
import com.example.presentation.routes.root
import com.example.presentation.routes.quizQuestions.deleteQuizQuestions
import com.example.presentation.routes.quizQuestions.getAllQuizQuestions
import com.example.presentation.routes.quizQuestions.getQuizQuestionsById
import com.example.presentation.routes.quizQuestions.upsertQuizQuestion
import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configureRouting() {

    val mongoDatabase = DatabseFactory.create()
    val quizQuestionRepository : QuizQuestionRepositoryInterface = QuizQuestionInterfaceImplementation(mongoDatabase)
    routing {
        root()

        getAllQuizQuestions(quizQuestionRepository)
        upsertQuizQuestion(quizQuestionRepository)

        getQuizQuestionsById(quizQuestionRepository)
        deleteQuizQuestions(quizQuestionRepository)
    }
}