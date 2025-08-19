package com.example.data.repository
import com.example.data.util.conatnts.QUESTION_COLLECTION_NAME
import com.example.domain.model.QuizQuestions
import com.example.domain.repository.QuizQuestionRepositoryInterface
import com.mongodb.kotlin.client.coroutine.MongoDatabase

class QuizQuestionInterfaceImplementation(
    mongoDatabase : MongoDatabase
) : QuizQuestionRepositoryInterface {

    val questionCollection=mongoDatabase
        .getCollection<QuizQuestions>(QUESTION_COLLECTION_NAME)

    val quizQuestion = mutableListOf<QuizQuestions>()

    override suspend fun getAllQuizQuestions(
        topicCode: Int?,
        limit: Int?
    ): List<QuizQuestions> {
       return if(topicCode!=null){
           quizQuestion
               .filter { it.topicCode==topicCode }
               .take(limit ?: quizQuestion.size)
       }
       else {
           quizQuestion.take(quizQuestion.size)
       }
    }

    override suspend fun getQuizQuestionById(id: String): QuizQuestions? {
        return quizQuestion.find{ it.id==id }
    }

    override suspend fun deleteQuizQuestionById(id: String): Boolean {
        return quizQuestion.removeIf { it.id == id }
    }

    override suspend fun upsertQuizQuestion(questions: QuizQuestions){
        questionCollection.insertOne(questions)
    }
}