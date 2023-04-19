package com.example.Serius

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Window
import android.view.WindowManager
import android.widget.Button
import android.widget.TextView
import com.example.quizviolence.R

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN)
        supportActionBar?.hide();
        setContentView(R.layout.activity_result)
        val name1 = findViewById<TextView>(R.id.tv_name)
        val final :Long
        val username=intent.getStringExtra(Consts.USER_NAME)
        name1.text=username
        intent.getIntExtra(Consts.TOTAL_QUESTIONS,0)
        val timerLeftInMillis = intent.getLongExtra(Consts.TIMER_LEFT, 0)
        val timerLeftInSeconds = (timerLeftInMillis / 1000)+1 // convert to seconds
        val correctAns = intent.getIntExtra(Consts.CORRECT_ANSWERS,0)
        val score = findViewById<TextView>(R.id.tv_score)
        if (correctAns!=0){
        final=(30*correctAns-timerLeftInSeconds)*100}
        else{final=0}
        score.text= "Your score is $final"


        val button1= findViewById<Button>(R.id.btn_finish)
        button1.setOnClickListener{
            startActivity(Intent(this,MainActivity::class.java))
        }
    }
}