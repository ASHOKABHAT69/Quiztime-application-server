package com.example.data.databse
import com.example.data.util.conatnts.MONGO_DATABASE_NAME
import com.mongodb.kotlin.client.coroutine.MongoClient
import com.mongodb.kotlin.client.coroutine.MongoDatabase

object DatabseFactory  {

    fun create() : MongoDatabase{
        val connectionString =System.getenv("MONGO_URI") ?: throw IllegalArgumentException("mongo_uri is not set")
        val mongoClient = MongoClient.create(connectionString)
        return mongoClient.getDatabase(MONGO_DATABASE_NAME)
    }
}