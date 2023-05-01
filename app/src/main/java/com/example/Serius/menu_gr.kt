package com.example.Serius

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class menu_gr : AppCompatActivity(), View.OnClickListener {

    private lateinit var button1:Button
    private lateinit var button2:Button
    private lateinit var  button3:Button
    private lateinit var  button4:Button
    private lateinit var button5:Button
    private lateinit var button6:Button
    private lateinit var button7:Button
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN)
        supportActionBar?.hide();
        setContentView(R.layout.greek_menu)
        button1= findViewById<Button>(R.id.btn_wr)
        button2= findViewById<Button>(R.id.btn_multiple)
        button3=findViewById(R.id.gr_lang)
        button4=findViewById(R.id.btn_create)
        button5=findViewById(R.id.btn_playS)
        button6=findViewById(R.id.btn_back)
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
                val intent = Intent(this, multiple_gr::class.java)
                startActivity(intent)
                finish()
            }
            button2.id -> {
                val intent = Intent(this, europeanHistory_gr::class.java)
                startActivity(intent)
                finish()
            }
            button3.id ->{
                val intent = Intent(this, lang_gr_gr::class.java)
                startActivity(intent)
                finish()
            }
            button4.id ->{
                val intent = Intent(this, create_gr::class.java)
                startActivity(intent)
                finish()
            }
            button5.id ->{
                val intent = Intent(this, playS_gr::class.java)
                startActivity(intent)
                finish()
            }
            button6.id ->{
                startActivity(Intent(this,loginactivity_gr::class.java))
            }
            button7.id->{
                val intent = Intent(this, menu_en::class.java)
                startActivity(intent)
                finish()
            }
        }


    }
    override fun onBackPressed() {
        // do nothing or display a message if you want
    }
}