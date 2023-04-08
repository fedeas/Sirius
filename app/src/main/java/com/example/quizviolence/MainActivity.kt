package com.example.quizviolence
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_FULLSCREEN
        val text: TextView = findViewById<TextView>(R.id.et_name)
        val button: Button = findViewById<Button>(R.id.btn_start)
        button.setOnClickListener {
        if(text.text.toString().isEmpty()){
               Toast.makeText(this,"Please enter Name",Toast.LENGTH_SHORT).show()
            }
        else{
            val intent = Intent(this, QuestionMenu::class.java)
            intent.putExtra(Consts.USER_NAME,text.text.toString())
            startActivity(intent)
            finish()
            }
        }

    }
    }