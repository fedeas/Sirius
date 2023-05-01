package com.example.Serius
import android.content.Context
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

class loginactivity_gr : AppCompatActivity(),View.OnClickListener {
    private lateinit var button1: Button
    private lateinit var buttonG: Button
    private lateinit var buttonE: Button
    private lateinit var username: TextView
    private lateinit var password: TextView
    private lateinit var register: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN)
        supportActionBar?.hide();
        setContentView(R.layout.login_greek)
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_FULLSCREEN
        username = findViewById<TextView>(R.id.et_name)
        password= findViewById(R.id.et_password)
        button1 = findViewById<Button>(R.id.btn_start)
        buttonG = findViewById(R.id.tv_languageG)
        buttonE = findViewById(R.id.tv_languageE)
        register= findViewById(R.id.btn_register)
        button1.setOnClickListener(this)
        buttonE.setOnClickListener(this)
        buttonG.setOnClickListener(this)
        register.setOnClickListener(this)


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
                    Toast.makeText(this,"Παρακαλώ δώστε όνομα",Toast.LENGTH_SHORT).show()
                }
                else if (password.text.toString().isEmpty()){
                    Toast.makeText(this,"Παρακαλώ δώστε κωδικό",Toast.LENGTH_SHORT).show()
                }
                else{
                    val dbHelper = MyDatabaseHelper(this)
                    val isLogin = dbHelper.loginOrRegister(username.text.toString(), password.text.toString())

                    if (isLogin){
                        Consts.USER_NAME=username.text.toString()
                        Consts.PASSWORD=password.text.toString()
                        val intent = Intent(this, menu_gr::class.java)
                        intent.putExtra(Consts.USER_NAME,username.text.toString())
                        intent.putExtra(Consts.PASSWORD,password.text.toString())
                        startActivity(intent)
                        finish()
                    }
                    else{
                        Toast.makeText(this,"Αυτός ο χρήστης δεν υπάρχει. Παρακαλώ δώστε έγκυρο όνομα/κωδικό ή κάνετε εγγραφή",Toast.LENGTH_SHORT).show()
                    }
                }
            }
            buttonE.id ->{
                val intent = Intent(this, loginactivity_en::class.java)
                startActivity(intent)
                finish()
            }
            buttonG.id ->{
            }
            register.id ->{
                if(username.text.toString().isEmpty()){
                    Toast.makeText(this,"Παρακαλώ δώστε όνομα",Toast.LENGTH_SHORT).show()
                }
                else if (password.text.toString().isEmpty()){
                    Toast.makeText(this,"Παρακαλώ δώστε κωδικό",Toast.LENGTH_SHORT).show()
                }
                else{
                val dbHelper = MyDatabaseHelper(this)
                val isRegistered = dbHelper.register(username.text.toString(), password.text.toString())

                if (isRegistered){
                    Toast.makeText(this,"Ο χρήστης υπάρχει",Toast.LENGTH_SHORT).show()
                }
                else{
                    Consts.USER_NAME=username.text.toString()
                    Consts.PASSWORD=password.text.toString()
                    val intent = Intent(this, menu_gr::class.java)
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
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(username.windowToken, 0)
        imm.hideSoftInputFromWindow(password.windowToken, 0)
    }
    override fun onBackPressed() {
        // do nothing or display a message if you want
    }
}