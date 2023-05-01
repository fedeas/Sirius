package com.example.Serius

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LeaderL_en: AppCompatActivity(), View.OnClickListener {
    private lateinit var textView1: TextView
    private lateinit var button1: Button

    @SuppressLint("Range")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN)
        supportActionBar?.hide()
        setContentView(R.layout.leaderboard)

        textView1 = findViewById(R.id.text_view)
        button1 = findViewById(R.id.back_button)
        button1.setOnClickListener(this)
        val dbHelper = MyDatabaseHelper(applicationContext)
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM playerGrLang ORDER BY u_score DESC", null)
        val dataList = ArrayList<String>()
        if (cursor.moveToFirst()) {
            do {
                val name = cursor.getString(cursor.getColumnIndex("u_name"))
                val score = cursor.getInt(cursor.getColumnIndex("u_score"))
                val dataString = "Name: $name, Score: $score"
                dataList.add(dataString)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()

        // Convert dataList to a single string with one entry per line
        val leaderboardString = dataList.joinToString("\n")

        // Set the leaderboard string as the text of the TextView
        textView1.text = leaderboardString
    }



    override fun onClick(p0: View?) {
        when (p0?.id) {
            button1.id ->{
                startActivity(Intent(this,ResultGr_lang_en::class.java))
            }
        }
    }
    override fun onBackPressed() {
        // do nothing or display a message if you want
    }
}