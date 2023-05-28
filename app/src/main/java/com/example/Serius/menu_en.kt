package com.example.Serius

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class menu_en : AppCompatActivity(), View.OnClickListener {

    private lateinit var button1:Button
    private lateinit var button2:Button
    private lateinit var button3:Button
    private lateinit var button4:Button
    private lateinit var button5:Button
    private lateinit var button6:Button
    private lateinit var button7:Button
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN)
        supportActionBar?.hide();
        setContentView(R.layout.english_menu)

        button1= findViewById<Button>(R.id.btn_wr)
        button2= findViewById<Button>(R.id.btn_multiple)
        button3= findViewById(R.id.btn_create)
        button4= findViewById(R.id.btn_playS)
        button5= findViewById(R.id.btn_back)
        button6= findViewById(R.id.gr_lang)
        button7=findViewById(R.id.btn_change_lang)
        button1.setOnClickListener(this)
        button2.setOnClickListener(this)
        button3.setOnClickListener(this)
        button4.setOnClickListener(this)
        button5.setOnClickListener(this)
        button6.setOnClickListener(this)
        button7.setOnClickListener(this)
    }

    override fun onClick(p0: View?) {
        when (p0?.id) {
            button1.id -> {
                val intent = Intent(this, multiple_en::class.java)
                startActivity(intent)
                finish()
            }
            button2.id -> {
                val intent = Intent(this, europeanHistory_en::class.java)
                startActivity(intent)
                finish()
            }
            button3.id -> {
                val intent = Intent(this, create_en::class.java)
                startActivity(intent)
                finish()
            }
            button4.id ->{
                val db = MyDatabaseHelper(applicationContext).writableDatabase
                // Assuming you have already opened a writable database connection
                val tableName = "create_new_en"

                val cursor = db.rawQuery("SELECT COUNT(*) FROM $tableName", null)

                cursor.moveToFirst()

                val count = cursor.getInt(0)

                cursor.close()

                if (count == 0) {
                    Toast.makeText(this,"You haven't created any sessions yet", Toast.LENGTH_SHORT).show()
                } else {
                    val intent = Intent(this, selecten::class.java)
                    startActivity(intent)
                    finish()
                }

            }
            button5.id -> {
                startActivity(Intent(this,loginactivity_en::class.java))
            }
            button6.id -> {
                val intent = Intent(this, lang_gr_en::class.java)
                startActivity(intent)
                finish()
            }
            button7.id->{
                val intent = Intent(this, menu_gr::class.java)
                startActivity(intent)
                finish()
            }
        }


    }
    override fun onBackPressed() {
        // do nothing or display a message if you want
    }
}