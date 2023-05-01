package com.example.Serius

import android.content.Intent
import android.os.Bundle
import android.view.Window
import android.view.WindowManager
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity_gr : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN)
        supportActionBar?.hide();
        setContentView(R.layout.resultsimple_gr)
        val name1 = findViewById<TextView>(R.id.tv_name)
        val password:String
        password=Consts.PASSWORD
        val final :Long
        name1.text=Consts.USER_NAME
        val totalq=intent.getIntExtra(Consts.TOTAL_QUESTIONS,0)
        val timerLeftInMillis = intent.getLongExtra(Consts.TIMER_LEFT, 0)
        val timerLeftInSeconds = (timerLeftInMillis / 1000)+1 // convert to seconds
        val correctAns = intent.getIntExtra(Consts.CORRECT_ANSWERS,0)
        val total = findViewById<TextView>(R.id.tv_congs)
        total.text= "Απαντήσατε σωστά σε $correctAns απο τις $totalq ερωτήσεις"
        val score = findViewById<TextView>(R.id.tv_score)
        if (correctAns!=0){
            final=(30*correctAns+timerLeftInSeconds)
        }
        else{final=0}
        score.text= "Το σκόρ σας είναι $final"
        val dbHelper = MyDatabaseHelper(this)
        dbHelper.updateScore(name1.text.toString(),password,final)

        val button1= findViewById<Button>(R.id.btn_finish)
        button1.setOnClickListener{
            startActivity(Intent(this,menu_gr::class.java))
        }
    }
    override fun onBackPressed() {
        // do nothing or display a message if you want
    }
}