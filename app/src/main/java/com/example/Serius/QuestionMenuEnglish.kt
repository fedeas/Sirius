package com.example.Serius

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.quizviolence.R

class QuestionMenuEnglish : AppCompatActivity(), View.OnClickListener {

    private lateinit var button1:Button
    private lateinit var button2:Button

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN)
        supportActionBar?.hide();
        setContentView(R.layout.activity_menuenglish)
        button1= findViewById<Button>(R.id.btn_wr)
        button2= findViewById<Button>(R.id.btn_multiple)
        button1.setOnClickListener(this)
        button2.setOnClickListener(this)
    }

    override fun onClick(p0: View?) {
        when (p0?.id) {
            button1.id -> {
                val intent = Intent(this, WRActivity::class.java)
                startActivity(intent)
                finish()
            }
            button2.id -> {
                val intent = Intent(this, QuizQuestions::class.java)
                startActivity(intent)
                finish()
            }
        }


    }
}