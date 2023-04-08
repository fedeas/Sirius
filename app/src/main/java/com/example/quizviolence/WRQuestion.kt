package com.example.quizviolence

data class WRQuestion (
    val id:Int,
    val question: String,
    val explanation:String,
    val optionOne: String,
    val optionTwo: String,
    val correctAns: Int
)