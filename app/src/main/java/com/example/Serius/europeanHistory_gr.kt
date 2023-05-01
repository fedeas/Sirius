package com.example.Serius

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Typeface
import android.media.MediaPlayer
import android.os.Build
import android.os.Bundle
import android.os.SystemClock
import android.text.method.ScrollingMovementMethod
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.*
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class europeanHistory_gr: AppCompatActivity(), View.OnClickListener {
    private lateinit var scrollnew:ScrollView
    private var mCurrentPos: Int = 1
    //private var rwList: ArrayList<WRQuestion>?= null
    private var mSelectedOptionPos: Int = 0
    private var mCorrectAns: Int=0
    private var mUserName: String?= null
    private var totaltime: Long= 0
    private lateinit var progress1: TextView
    private lateinit var progressBar1: ProgressBar
    private lateinit var question1: TextView
    private lateinit var explanation:TextView
    private lateinit var textView1: TextView
    private lateinit var textView2: TextView
    private lateinit var button1: Button
    private lateinit var view_timer: Chronometer
    var startTime: Long = 0
    var lifes:Int=3
    private lateinit var quizMusic: MediaPlayer
    private lateinit var rightAns: MediaPlayer
    private lateinit var wrongAns: MediaPlayer
    private var remainingTime = 30000L
    var rwList = ArrayList<WRQuestion>()

    @SuppressLint("Range")
    @RequiresApi(Build.VERSION_CODES.N)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN)
        supportActionBar?.hide()
        setContentView(R.layout.true_false_gr)
        scrollnew=findViewById(R.id.scrollView2)
        view_timer=findViewById(R.id.view_timer)
        mUserName=intent.getStringExtra(Consts.USER_NAME)
        progress1 = findViewById(R.id.tv_progress)
        progressBar1 = findViewById(R.id.progressBar)
        question1 = findViewById(R.id.tv_question)
        textView1 = findViewById(R.id.tv_option_one)
        textView2 = findViewById(R.id.tv_option_two)
        button1= findViewById(R.id.btn_submit)
        explanation=findViewById(R.id.tv_explanation)
        //rwList = Consts.getrwList()
        setQuestion()
        button1.setOnClickListener(null)

    }

    @SuppressLint("Range", "SetTextI18n")
    @RequiresApi(Build.VERSION_CODES.N)
    private fun setQuestion() {
        explanation.text=""
        explanation.movementMethod = ScrollingMovementMethod()
        quizMusic = MediaPlayer.create(this, R.raw.p_timer)
        quizMusic.start()
        button1.setOnClickListener(null)
        view_timer.isCountDown = true
        view_timer.base = SystemClock.elapsedRealtime() + 30000
        view_timer.start()
        startTime = System.currentTimeMillis()
        textView1.setOnClickListener(this)
        textView2.setOnClickListener(this)
        defaultOptionView()

        val dbHelper = MyDatabaseHelper(applicationContext)
        this.rwList= dbHelper.geteurDatagr()

        val questionListNew = rwList!![mCurrentPos - 1]
        if (mCurrentPos > rwList!!.size) {
            button1.text = "τερματισμος"
        } else {
            button1.text = "καταχωρηση"
        }
        progressBar1.progress = mCurrentPos
        progressBar1.max = rwList!!.size
        progress1.text = "$mCurrentPos" + "/" + progressBar1.max
        question1.text = questionListNew.question
        textView1.text = questionListNew.optionOne
        textView2.text = questionListNew.optionTwo
        explanation.text=questionListNew.explanation
        explanation.visibility = View.INVISIBLE
        view_timer.onChronometerTickListener =
            Chronometer.OnChronometerTickListener { chronometer ->
                remainingTime = chronometer.base - SystemClock.elapsedRealtime()
                if (remainingTime <= 0) {
                    val question = rwList?.get(mCurrentPos - 1)
                    textView1.setOnClickListener(null)
                    textView2.setOnClickListener(null)
                    view_timer.stop()
                    quizMusic.stop()
                    wrongAns = MediaPlayer.create(this, R.raw.p_wrong)
                    wrongAns.start()
                    lifes -= 1
                    button1.setOnClickListener(this)
                    if (lifes == 0) {
                        val life_image = findViewById<ImageView>(R.id.life1)
                        life_image.setImageResource(R.drawable.ic_empty)
                        Consts.CORRECT_ANSWERS1=mCorrectAns.toString()
                        Consts.TOTAL_QUESTIONS1=rwList!!.size.toString()
                        Consts.TIMER_LEFT1=totaltime.toString()

                        val intent = Intent(this, ResultEu_gr::class.java)
                        intent.putExtra(Consts.USER_NAME, mUserName)
                        intent.putExtra(Consts.TIMER_LEFT, totaltime)
                        intent.putExtra(Consts.CORRECT_ANSWERS, mCorrectAns)
                        intent.putExtra(Consts.TOTAL_QUESTIONS, rwList!!.size)
                        startActivity(intent)
                    }
                    if (lifes == 2) {
                        val life_image = findViewById<ImageView>(R.id.life3)
                        life_image.setImageResource(R.drawable.ic_empty)
                    }
                    if (lifes == 1) {
                        val life_image = findViewById<ImageView>(R.id.life2)
                        life_image.setImageResource(R.drawable.ic_empty)
                    }
                    ansView(question!!.correctAns, R.drawable.correct_option_boarder_bg)
                    if (mCurrentPos == rwList!!.size) {
                        button1.text = "τερματισμος"
                    } else {
                        button1.text = " επομενη ερωτηση"
                    }
                    mSelectedOptionPos = 0
                }
            }
    }

    private fun ansView(answer: Int, drawableView: Int) {
        when(answer){
            1 ->{
                textView1.background = ContextCompat.getDrawable(this,drawableView)
            }
            2 ->{
                textView2.background = ContextCompat.getDrawable(this,drawableView)
            }
        }
    }

    private fun defaultOptionView() {
        val options=ArrayList<TextView>()
        scrollnew.scrollTo(0,0)
        options.add(0,textView1)
        options.add(1,textView2)
        options.add(2,explanation)
        for (option in options){
            option.setTextColor(0xFF7A8089.toInt())
            option.typeface= Typeface.DEFAULT
            option.background= ContextCompat.getDrawable(this, R.drawable.default_option_boarder_bg)
        }
    }


    @RequiresApi(Build.VERSION_CODES.N)
    override fun onClick(p0: View?) {
        wrongAns = MediaPlayer.create(this, R.raw.p_wrong)
        rightAns = MediaPlayer.create(this, R.raw.p_right)
        val question = rwList?.get(mCurrentPos - 1)
        when (p0?.id) {
            textView1.id -> {
                button1.setOnClickListener(this)
                selectedOptionView(textView1, 1)
            }
            textView2.id -> {
                button1.setOnClickListener(this)
                selectedOptionView(textView2, 2)
            }
            button1.id -> {
                textView1.setOnClickListener(null)
                textView2.setOnClickListener(null)
                if (mSelectedOptionPos == 0) {
                    mCurrentPos++
                    when {
                        mCurrentPos <= rwList!!.size -> {
                            wrongAns.stop()
                            rightAns.stop()
                            setQuestion()
                        }
                        else -> {
                            Consts.CORRECT_ANSWERS1=mCorrectAns.toString()
                            Consts.TOTAL_QUESTIONS1=rwList!!.size.toString()
                            Consts.TIMER_LEFT1=totaltime.toString()

                            val intent = Intent(this, ResultEu_gr::class.java)
                            intent.putExtra(Consts.USER_NAME, mUserName)
                            intent.putExtra(Consts.TIMER_LEFT, totaltime)
                            intent.putExtra(Consts.CORRECT_ANSWERS, mCorrectAns)
                            intent.putExtra(Consts.TOTAL_QUESTIONS, rwList!!.size)
                            startActivity(intent)
                        }
                    }
                } else {
                    if (button1.text == "καταχωρηση") {
                        if (question!!.correctAns != mSelectedOptionPos) {
                            ansView(mSelectedOptionPos, R.drawable.wrong_option_boarder_bg)
                            view_timer.stop()
                            quizMusic.stop()
                            wrongAns = MediaPlayer.create(this, R.raw.p_wrong)
                            wrongAns.start()
                            lifes -= 1
                            if (lifes == 0) {
                                val life_image = findViewById<ImageView>(R.id.life1)
                                life_image.setImageResource(R.drawable.ic_empty)
                                Consts.CORRECT_ANSWERS1=mCorrectAns.toString()
                                Consts.TOTAL_QUESTIONS1=rwList!!.size.toString()
                                Consts.TIMER_LEFT1=totaltime.toString()
                                val intent = Intent(this, ResultEu_gr::class.java)
                                intent.putExtra(Consts.USER_NAME, mUserName)
                                intent.putExtra(Consts.TIMER_LEFT, totaltime)
                                intent.putExtra(Consts.CORRECT_ANSWERS, mCorrectAns)
                                intent.putExtra(Consts.TOTAL_QUESTIONS, rwList!!.size)
                                startActivity(intent)
                            }
                            if (lifes == 2) {
                                val life_image = findViewById<ImageView>(R.id.life3)
                                life_image.setImageResource(R.drawable.ic_empty)
                            }
                            if (lifes == 1) {
                                val life_image = findViewById<ImageView>(R.id.life2)
                                life_image.setImageResource(R.drawable.ic_empty)
                            }
                        } else {
                            view_timer.stop()
                            quizMusic.stop()
                            rightAns = MediaPlayer.create(this, R.raw.p_right)
                            rightAns.start()
                            mCorrectAns++
                            totaltime += System.currentTimeMillis() - startTime
                            if (mCorrectAns % 5 == 0) {
                                lifes += 1
                                if (lifes == 2) {
                                    val life_image = findViewById<ImageView>(R.id.life2)
                                    life_image.setImageResource(R.drawable.ic_full)
                                }
                                if (lifes == 3) {
                                    val life_image = findViewById<ImageView>(R.id.life3)
                                    life_image.setImageResource(R.drawable.ic_full)
                                }
                            }
                        }
                        explanation.visibility = View.VISIBLE
                        ansView(question.correctAns, R.drawable.correct_option_boarder_bg)
                    }

                    if (mCurrentPos == rwList!!.size) {
                        button1.text = "τερματισμος"
                    } else {
                        button1.text = "επομενη ερωτηση"
                    }
                    mSelectedOptionPos = 0
                }
            }
        }
    }

    private fun selectedOptionView(tv: TextView, selectedOptionNumber: Int) {
        defaultOptionView()
        mSelectedOptionPos= selectedOptionNumber
        tv.setTextColor(0xFF363A43.toInt())
        tv.setTypeface(tv.typeface,Typeface.BOLD)
        tv.background=ContextCompat.getDrawable(this,R.drawable.selected_option_boarder_bg)
    }
    override fun onBackPressed() {
        // do nothing or display a message if you want
    }
}