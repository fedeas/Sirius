package com.example.Serius

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class selectgr: AppCompatActivity(), View.OnClickListener {
    private lateinit var button: Button
    private lateinit var button2: Button
    private lateinit var select1: TextView

    @SuppressLint("Range")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        this.getWindow().setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )
        supportActionBar?.hide()
        setContentView(R.layout.selectsession_gr)
        select1 = findViewById(R.id.a_session)
        button = findViewById(R.id.submit)
        button.setOnClickListener(this)
        button2 = findViewById(R.id.btn_back)
        button2.setOnClickListener(this)
        val dbHelper = MyDatabaseHelper(this)
        val db = dbHelper.writableDatabase

        val cursor =
            db.rawQuery("SELECT * FROM create_new_gr WHERE name=?", arrayOf(Consts.USER_NAME))


        if (cursor != null && cursor.moveToFirst()) {
            // Assuming 'select1' is your TextView

            val sNameSet = HashSet<String>()
// Populate the HashSet with values (your existing code)
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    val sNameValue = cursor.getString(cursor.getColumnIndex("sName"))
                    sNameSet.add(sNameValue)
                } while (cursor.moveToNext())
            }

// Create a SpannableStringBuilder to build the text with clickable spans
            val spannableStringBuilder = SpannableStringBuilder()

// Iterate over each line in the HashSet and add clickable spans
            for (sNameValue in sNameSet) {
                // Append the line to the SpannableStringBuilder
                spannableStringBuilder.append(sNameValue)
                spannableStringBuilder.append("\n")

                // Get the start and end indices of the line
                val startIndex = spannableStringBuilder.length - sNameValue.length - 1
                val endIndex = spannableStringBuilder.length - 1

                // Create a clickable span for the line
                val clickableSpan = object : ClickableSpan() {
                    override fun onClick(widget: View) {
                        // Handle the click event here
                        // For example, display a toast with the clicked value
                        val clickedValue = spannableStringBuilder.substring(startIndex, endIndex)
                        Toast.makeText(
                            applicationContext,
                            "Clicked: $clickedValue",
                            Toast.LENGTH_SHORT
                        ).show()
                        Consts.SNAME = clickedValue
                    }
                }

                // Set the clickable span for the line
                spannableStringBuilder.setSpan(
                    clickableSpan,
                    startIndex,
                    endIndex,
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }

// Set the text of the TextView as the SpannableStringBuilder
            select1.text = spannableStringBuilder

// Make the TextView clickable
            select1.movementMethod = LinkMovementMethod.getInstance()

        }

    }


    override fun onClick(p0: View?) {
        when (p0?.id) {
            button.id -> {
                if (Consts.SNAME.isNullOrEmpty()) {
                    Toast.makeText(
                        this,
                        "Επιλέξτε το παιχνίδι σας και πατήστε έναρξη",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    val dbHelper = MyDatabaseHelper(this)
                    val db = dbHelper.writableDatabase
                    val sName = "matching_sName"
                    val name = "matching_name"

                    val whereClause = "sName = ? AND name = ?"
                    val whereArgs = arrayOf(Consts.SNAME, Consts.USER_NAME)

                    val cursor =
                        db.query("create_new_gr", null, whereClause, whereArgs, null, null, null)

                    if (cursor != null && cursor.count > 0) {
                        // Record exists, show a toast message
                        Toast.makeText(this, "Έναρξη παιχνιδιού", Toast.LENGTH_SHORT).show()
                        val intent = Intent(this, playS_gr::class.java)
                        intent.putExtra(Consts.SNAME, Consts.SNAME)
                        startActivity(intent)
                        finish()
                    } else {
                        // Record does not exist
                        Toast.makeText(this, "Το παιχνίδι δεν βρέθηκε", Toast.LENGTH_SHORT).show()
                    }

                    cursor?.close()
                    db?.close()
                }
            }
            button2.id -> {
                val intent = Intent(this, menu_gr::class.java)
                startActivity(intent)
                finish()
            }
        }
    }
}
