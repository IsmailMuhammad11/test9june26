package com.example.lifehackquizapp

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    data class Flashcard(
        val statement: String,
        val isHack: Boolean,
        val explanation: String
    )

    private val questions = listOf(
        Flashcard(
            "Putting your phone in rice fixes water damage.",
            false,
            "This is an urban myth. Rice does not properly repair water damage."
        ),
        Flashcard(
            "Using keyboard shortcuts can save time.",
            true,
            "This is a real life hack. Shortcuts help improve productivity."
        ),
        Flashcard(
            "Drinking coffee removes the need for sleep.",
            false,
            "This is a myth. Sleep is still important for your health."
        ),
        Flashcard(
            "Writing a to-do list can help you stay organised.",
            true,
            "This is a useful life hack for planning your day."
        ),
        Flashcard(
            "Closing all background apps always makes your phone faster.",
            false,
            "This is mostly a myth. Phones already manage apps automatically."
        )
    )

    private var currentQuestionIndex = 0
    private var score = 0
    private val userAnswers = mutableListOf<String>()

    private lateinit var welcomeLayout: LinearLayout
    private lateinit var quizLayout: LinearLayout
    private lateinit var scoreLayout: LinearLayout
    private lateinit var reviewLayout: LinearLayout

    private lateinit var questionText: TextView
    private lateinit var feedbackText: TextView
    private lateinit var scoreText: TextView
    private lateinit var reviewText: TextView

    private lateinit var hackButton: Button
    private lateinit var mythButton: Button
    private lateinit var nextButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        welcomeLayout = findViewById(R.id.welcomeLayout)
        quizLayout = findViewById(R.id.quizLayout)
        scoreLayout = findViewById(R.id.scoreLayout)
        reviewLayout = findViewById(R.id.reviewLayout)

        questionText = findViewById(R.id.questionText)
        feedbackText = findViewById(R.id.feedbackText)
        scoreText = findViewById(R.id.scoreText)
        reviewText = findViewById(R.id.reviewText)

        hackButton = findViewById(R.id.hackButton)
        mythButton = findViewById(R.id.mythButton)
        nextButton = findViewById(R.id.nextButton)

        val startButton: Button = findViewById(R.id.startButton)
        val reviewButton: Button = findViewById(R.id.reviewButton)
        val restartButton: Button = findViewById(R.id.restartButton)

        startButton.setOnClickListener {
            showQuizScreen()
        }

        hackButton.setOnClickListener {
            checkAnswer(true)
        }

        mythButton.setOnClickListener {
            checkAnswer(false)
        }

        nextButton.setOnClickListener {
            currentQuestionIndex++

            if (currentQuestionIndex < questions.size) {
                displayQuestion()
            } else {
                showScoreScreen()
            }
        }

        reviewButton.setOnClickListener {
            showReviewScreen()
        }

        restartButton.setOnClickListener {
            restartQuiz()
        }
    }

    private fun showQuizScreen() {
        welcomeLayout.visibility = View.GONE
        quizLayout.visibility = View.VISIBLE
        scoreLayout.visibility = View.GONE
        reviewLayout.visibility = View.GONE

        displayQuestion()
    }

    private fun displayQuestion() {
        val question = questions[currentQuestionIndex]

        questionText.text = question.statement
        feedbackText.text = ""

        hackButton.isEnabled = true
        mythButton.isEnabled = true
        nextButton.visibility = View.GONE
    }

    private fun checkAnswer(userChoice: Boolean) {
        val question = questions[currentQuestionIndex]

        if (userChoice == question.isHack) {
            score++
            feedbackText.text = "Correct! ${question.explanation}"
            userAnswers.add("Question ${currentQuestionIndex + 1}: Correct")
        } else {
            feedbackText.text = "Wrong! ${question.explanation}"
            userAnswers.add("Question ${currentQuestionIndex + 1}: Wrong")
        }

        hackButton.isEnabled = false
        mythButton.isEnabled = false
        nextButton.visibility = View.VISIBLE
    }

    private fun showScoreScreen() {
        quizLayout.visibility = View.GONE
        scoreLayout.visibility = View.VISIBLE

        val message = if (score >= 4) {
            "Master Hacker! Great job!"
        } else {
            "Stay Safe Online! Keep practising."
        }

        scoreText.text = "Your Score: $score out of ${questions.size}\n\n$message"
    }

    private fun showReviewScreen() {
        scoreLayout.visibility = View.GONE
        reviewLayout.visibility = View.VISIBLE

        val reviewBuilder = StringBuilder()

        for (i in questions.indices) {
            reviewBuilder.append("Question ${i + 1}\n")
            reviewBuilder.append("${questions[i].statement}\n")
            reviewBuilder.append("Correct Answer: ")
            reviewBuilder.append(if (questions[i].isHack) "Hack" else "Myth")
            reviewBuilder.append("\n")
            reviewBuilder.append("Explanation: ${questions[i].explanation}\n")
            reviewBuilder.append("Your Result: ${userAnswers[i]}\n\n")
        }

        reviewText.text = reviewBuilder.toString()
    }

    private fun restartQuiz() {
        currentQuestionIndex = 0
        score = 0
        userAnswers.clear()

        reviewLayout.visibility = View.GONE
        welcomeLayout.visibility = View.VISIBLE
    }
}