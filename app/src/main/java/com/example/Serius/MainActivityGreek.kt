package com.example.Serius
import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import com.example.quizviolence.R

class MainActivityGreek : AppCompatActivity(),View.OnClickListener {
    private lateinit var button1: Button
    private lateinit var buttonG: ImageButton
    private lateinit var buttonE: ImageButton
    private lateinit var text: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN)
        supportActionBar?.hide();
        setContentView(R.layout.activity_maingreek)
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_FULLSCREEN
        text = findViewById<TextView>(R.id.et_name)
        button1 = findViewById<Button>(R.id.btn_start)
        buttonG = findViewById<ImageButton>(R.id.tv_languageG)
        buttonE = findViewById<ImageButton>(R.id.tv_languageE)
        button1.setOnClickListener(this)
        buttonE.setOnClickListener(this)
        buttonG.setOnClickListener(this)

        val parentLayout = findViewById<View>(android.R.id.content)
        parentLayout.setOnTouchListener { _, _ ->
            hideKeyboard()
            false
        }
    }

    override fun onClick(p0: View?) {

        when (p0?.id) {
            button1.id ->{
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
            buttonE.id ->{
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            }
            buttonG.id ->{
            }
        }
    }
    private fun hideKeyboard() {
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(text.windowToken, 0)
    }
}