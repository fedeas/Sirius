package com.example.Serius

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultGr_lang_en: AppCompatActivity(), View.OnClickListener {
    private lateinit var button1: Button
    private lateinit var button2: Button
    private lateinit var button3: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN)
        supportActionBar?.hide();
        setContentView(R.layout.results_en)
        val name1 = findViewById<TextView>(R.id.tv_name)
        val final :Long
        name1.text=Consts.USER_NAME
        val totalq=intent.getIntExtra(Consts.TOTAL_QUESTIONS,0)
        val totalq1=Consts.TOTAL_QUESTIONS1
        val correctAns1=Consts.CORRECT_ANSWERS1.toInt()
        val timerLeftInMillis = intent.getLongExtra(Consts.TIMER_LEFT, 0)
        val timerLeftInMillis1= Consts.TIMER_LEFT1.toLong()
        val timerLeftInSeconds = (timerLeftInMillis1 / 1000)+1 // convert to seconds
        val correctAns = intent.getIntExtra(Consts.CORRECT_ANSWERS,0)
        val total = findViewById<TextView>(R.id.tv_congs)
        total.text= "You answered correct $correctAns1 out of $totalq1 questions"
        val score = findViewById<TextView>(R.id.tv_score)
        if (correctAns1!=0){
            final=(30*correctAns1+timerLeftInSeconds)
        }
        else{final=0}
        score.text= "Your score is $final"
        val dbHelper = MyDatabaseHelper(applicationContext)
        dbHelper.updateScoreGrLang(Consts.USER_NAME,Consts.PASSWORD,final)
        button1= findViewById<Button>(R.id.btn_finish)
        button1.setOnClickListener(this)
        button2= findViewById<Button>(R.id.btn_back)
        button2.setOnClickListener(this)
        button3= findViewById<Button>(R.id.btn_leader)
        button3.setOnClickListener(this)

    }

    override fun onClick(p0: View?) {
        when (p0?.id) {
            button1.id ->{
                val intent = Intent(this, loginactivity_en::class.java)
                startActivity(intent)
                finish()
            }
            button2.id ->{
                val intent = Intent(this, menu_en::class.java)
                startActivity(intent)
                finish()
            }
            button3.id ->{
                val intent = Intent(this, LeaderL_en::class.java)
                startActivity(intent)
                finish()
            }
        }
    }
    override fun onBackPressed() {
        // do nothing or display a message if you want
    }
}