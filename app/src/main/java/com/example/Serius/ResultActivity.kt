package com.example.Serius

import android.content.Intent
import android.os.Bundle
import android.view.Window
import android.view.WindowManager
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN)
        supportActionBar?.hide();
        setContentView(R.layout.resultsimple_en)
        val name1 = findViewById<TextView>(R.id.tv_name)
        val password:String
        password=Consts.PASSWORD
        val final :Long
        name1.text=Consts.USER_NAME
        intent.getIntExtra(Consts.TOTAL_QUESTIONS,0)
        val totalq1=Consts.TOTAL_QUESTIONS1
        val timerLeftInMillis = intent.getLongExtra(Consts.TIMER_LEFT, 0)
        val timerLeftInMillis1= Consts.TIMER_LEFT1.toLong()
        val timerLeftInSeconds = (timerLeftInMillis1 / 1000)+1 // convert to seconds
        val correctAns = intent.getIntExtra(Consts.CORRECT_ANSWERS,0)
        val correctAns1=Consts.CORRECT_ANSWERS1.toInt()
        val total = findViewById<TextView>(R.id.tv_congs)
        total.text= "You answered correct $correctAns out of $totalq1"
        val score = findViewById<TextView>(R.id.tv_score)
        if (correctAns1!=0){
        final=(30*correctAns1+timerLeftInSeconds)
        }
        else{final=0}
        score.text= "Your score is $final"
        val dbHelper = MyDatabaseHelper(this)
        dbHelper.updateScore(name1.text.toString(),password,final)

        val button1= findViewById<Button>(R.id.btn_finish)
        button1.setOnClickListener{
            startActivity(Intent(this,menu_en::class.java))
        }
    }
    override fun onBackPressed() {
        // do nothing or display a message if you want
    }
}