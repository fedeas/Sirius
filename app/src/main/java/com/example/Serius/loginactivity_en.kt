package com.example.Serius

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class loginactivity_en : AppCompatActivity(),View.OnClickListener {
    private lateinit var button1: Button
    private lateinit var buttonG: Button
    private lateinit var buttonE: Button
    private lateinit var username: TextView
    private lateinit var password: TextView
    private lateinit var register:Button
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN)
        supportActionBar?.hide();
        setContentView(R.layout.login_english)
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_FULLSCREEN
        username = findViewById<TextView>(R.id.et_name)
        password= findViewById(R.id.et_password)
        button1 = findViewById<Button>(R.id.btn_start)
        buttonG = findViewById(R.id.tv_languageG)
        buttonE = findViewById(R.id.tv_languageE)
        register= findViewById(R.id.btn_register)
        register.setOnClickListener(this)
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
                if(username.text.toString().isEmpty()){
                    Toast.makeText(this,"Please enter Name",Toast.LENGTH_SHORT).show()
                }
                else if (password.text.toString().isEmpty()){
                    Toast.makeText(this,"Please enter Password",Toast.LENGTH_SHORT).show()
                }
                else{
                    val dbHelper = MyDatabaseHelper(this)
                    val isLogin = dbHelper.loginOrRegister(username.text.toString(), password.text.toString())

                    if (isLogin){
                        Consts.USER_NAME=username.text.toString()
                        Consts.PASSWORD=password.text.toString()
                    val intent = Intent(this, menu_en::class.java)
                    intent.putExtra(Consts.USER_NAME,username.text.toString())
                        intent.putExtra(Consts.PASSWORD,password.text.toString())
                    startActivity(intent)
                    finish()
                    }
                    else{
                        Toast.makeText(this,"This user doesn't exist. Please enter valid username/password or register",Toast.LENGTH_SHORT).show()
                    }
                }
            }
            buttonE.id ->{

            }
            buttonG.id ->{
                val intent = Intent(this, loginactivity_gr::class.java)
                startActivity(intent)
                finish()
            }
            register.id ->{

                if(username.text.toString().isEmpty()){
                    Toast.makeText(this,"Please enter Name",Toast.LENGTH_SHORT).show()
                }
                else if (password.text.toString().isEmpty()){
                    Toast.makeText(this,"Please enter Password",Toast.LENGTH_SHORT).show()
                }
                else{
                val dbHelper = MyDatabaseHelper(this)
                val isRegistered = dbHelper.register(username.text.toString(), password.text.toString())

                if (isRegistered){
                    Toast.makeText(this,"This user already exists.",Toast.LENGTH_SHORT).show()
                }
                else{
                    Consts.USER_NAME=username.text.toString()
                    Consts.PASSWORD=password.text.toString()
                    val intent = Intent(this, menu_en::class.java)
                    intent.putExtra(Consts.USER_NAME,username.text.toString())
                    intent.putExtra(Consts.PASSWORD,password.text.toString())
                    startActivity(intent)
                    finish()
                }

            }
            }
        }
    }
    private fun hideKeyboard() {
        val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(username.windowToken, 0)
        imm.hideSoftInputFromWindow(password.windowToken, 0)
    }
    override fun onBackPressed() {
        // do nothing or display a message if you want
    }
}