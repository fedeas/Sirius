package com.example.Serius

import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class create_en: AppCompatActivity(), View.OnClickListener {


    private lateinit var que1: EditText
    private lateinit var ans1: EditText
    private lateinit var ans2: EditText
    private lateinit var ans3: EditText
    private lateinit var ans4: EditText
    private lateinit var ans5: EditText
    private lateinit var correctAns: EditText
    private lateinit var sname:EditText
    private lateinit var btn1: Button
    private lateinit var btn2: Button
    private lateinit var btn3:Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        this.getWindow().setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )
        supportActionBar?.hide()
        setContentView(R.layout.create_en)
        que1 = findViewById(R.id.q1)
        ans1 = findViewById(R.id.a1)
        ans2 = findViewById(R.id.a2)
        ans3 = findViewById(R.id.a3)
        ans4 = findViewById(R.id.a4)
        ans5 = findViewById(R.id.a5)
        sname = findViewById(R.id.sname)
        btn3=  findViewById(R.id.btn_delete)
        correctAns = findViewById(R.id.ca)
        btn1 = findViewById(R.id.btn)
        btn1.setOnClickListener(this)
        btn2 = findViewById(R.id.btn_back)
        btn2.setOnClickListener(this)
        btn3.setOnClickListener(this)
        val parentLayout = findViewById<View>(android.R.id.content)
        parentLayout.setOnTouchListener { _, _ ->
            hideKeyboard()
            false
        }
    }

    override fun onClick(p0: View?) {
        when (p0?.id) {
            btn1.id -> {
                if (sname.text.isNullOrEmpty()){
                    Toast.makeText(this, "Παρακαλώ εισάγετε το όνομα του παιχνιδιού", Toast.LENGTH_SHORT).show()
                }
                else {
                    if (que1.text.isNullOrEmpty()) {
                        Toast.makeText(this, "Please enter a valid question", Toast.LENGTH_SHORT)
                            .show()
                    } else {
                        if (ans1.text.isNullOrEmpty()) {
                            Toast.makeText(
                                this,
                                "Please enter the first answer",
                                Toast.LENGTH_SHORT
                            )
                                .show()
                        } else {
                            if (ans2.text.isNullOrEmpty()) {
                                Toast.makeText(
                                    this,
                                    "Please enter the second answer",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                if (correctAns.text.isEmpty()) {
                                    Toast.makeText(
                                        this,
                                        "Please enter the number of the correct answer",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                } else {
                                    if (correctAns.text.length == 1) {
                                        val number = correctAns.text.toString().toIntOrNull()
                                        if (number != null) {
                                            val dbHelper = MyDatabaseHelper(this).writableDatabase
                                            val values = ContentValues().apply {
                                                put("sName", sname.text.toString())
                                                put("question", que1.text.toString())
                                                put("optionOne", ans1.text.toString())
                                                put("optionTwo", ans2.text.toString())
                                                put("correctAns", correctAns.text.toString())
                                                put("name", Consts.USER_NAME)
                                            }
                                            if (ans3.text.isNullOrEmpty()) {
                                                values.putNull("optionThree")
                                            } else {
                                                values.put("optionThree", ans3.text.toString())
                                            }
                                            if (ans4.text.isNullOrEmpty()) {
                                                values.putNull("optionFour")
                                            } else {
                                                values.put("optionFour", ans4.text.toString())
                                            }
                                            if (ans5.text.isNullOrEmpty()) {
                                                values.putNull("optionFive")
                                            } else {
                                                values.put("optionFive", ans5.text.toString())
                                            }
                                            val cursor = dbHelper.query(
                                                "create_new_en",
                                                arrayOf("id"),
                                                "question = ? AND name = ?",
                                                arrayOf(que1.text.toString(), Consts.USER_NAME),
                                                null,
                                                null,
                                                null
                                            )

                                            if (cursor.moveToFirst()) {
                                                // the question and name already exist in the database, update the existing row
                                                val id =
                                                    cursor.getLong(cursor.getColumnIndexOrThrow("id"))
                                                dbHelper.update(
                                                    "create_new_en",
                                                    values,
                                                    "id = ?",
                                                    arrayOf(id.toString())
                                                )
                                                Toast.makeText(
                                                    this,
                                                    "Question updated successfully",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            } else {
                                                // the question and name do not exist in the database, insert a new row
                                                dbHelper.insert("create_new_en", null, values)
                                                Toast.makeText(
                                                    this,
                                                    "Question imported successfully",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                        } else {
                                            Toast.makeText(
                                                this,
                                                "Please enter the number of the correct answer",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    } else {
                                        Toast.makeText(
                                            this,
                                            "Please enter only one number of the correct answer",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                }
                            }
                        }

                    }
                }
            }
            btn2.id -> {
                val intent = Intent(this, menu_en::class.java)
                startActivity(intent)
                finish()
            }
            btn3.id ->{
                if (sname.text.isNullOrEmpty()){
                    Toast.makeText(this, "Παρακαλώ εισάγετε το όνομα του παιχνιδιού για τη διαγραφή του", Toast.LENGTH_SHORT).show()
                }
                else{
                    val dbHelper = MyDatabaseHelper(this)
                    val db = dbHelper.writableDatabase

                    val sName = "matching_sName"
                    val name = "matching_name"

                    val whereClause = "sName = ? AND name = ?"
                    val whereArgs = arrayOf(sname.text.toString(), Consts.USER_NAME)

                    db.delete("create_new_en", whereClause, whereArgs)
                    db.close()
                    Toast.makeText(this, "Delete successful", Toast.LENGTH_SHORT).show()
                }
            }
        }

    }

    private fun hideKeyboard() {
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(sname.windowToken, 0)
        imm.hideSoftInputFromWindow(que1.windowToken, 0)
        imm.hideSoftInputFromWindow(ans1.windowToken, 0)
        imm.hideSoftInputFromWindow(ans2.windowToken, 0)
        imm.hideSoftInputFromWindow(ans3.windowToken, 0)
        imm.hideSoftInputFromWindow(ans4.windowToken, 0)
        imm.hideSoftInputFromWindow(ans5.windowToken, 0)
        imm.hideSoftInputFromWindow(correctAns.windowToken, 0)
    }
    override fun onBackPressed() {
        // do nothing or display a message if you want
    }
    fun isInputInteger(input: String): Boolean {
        try {
            input.toInt()
            return true
        } catch (e: NumberFormatException) {
            return false
        }
    }
}