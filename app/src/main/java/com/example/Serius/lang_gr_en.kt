package com.example.Serius

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class lang_gr_en : AppCompatActivity(), View.OnClickListener {

    private lateinit var button1:Button
    private lateinit var button2:Button
    private lateinit var button3:Button
    private lateinit var button4:Button

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN)
        supportActionBar?.hide();
        setContentView(R.layout.grlang_en)

        button1= findViewById<Button>(R.id.gr_lang_proverb)
        button2= findViewById<Button>(R.id.greek_lang_semantics)
        button3= findViewById(R.id.greek_lang_spell)
        button4= findViewById(R.id.btn_back)

        button1.setOnClickListener(this)
        button2.setOnClickListener(this)
        button3.setOnClickListener(this)
        button4.setOnClickListener(this)

    }

    override fun onClick(p0: View?) {
        when (p0?.id) {
            button1.id -> {
                val intent = Intent(this, lang_gr_en_proverb::class.java)
                startActivity(intent)
                finish()
            }
            button2.id -> {
                val intent = Intent(this, lang_gr_en_semantics::class.java)
                startActivity(intent)
                finish()
            }
            button3.id -> {
                val intent = Intent(this, lang_gr_en_spell::class.java)
                startActivity(intent)
                finish()
            }
            button4.id ->{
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