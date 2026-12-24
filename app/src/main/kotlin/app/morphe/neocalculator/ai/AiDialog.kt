package app.morphe.neocalculator.ai

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import app.morphe.neocalculator.R

class AiDialog(
    context: Context,
    private val question: String,
    result: String,
    private val useEquals: () -> Unit,
) : Dialog(context, R.style.Theme_Neo_Sheet) {
    private val answer = WrongAnswer.near(result)?.let { context.getString(R.string.ai_about, it) }
        ?: context.getString(R.string.ai_infinity)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.dialog_ai)
        window?.setGravity(Gravity.BOTTOM)
        window?.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        findViewById<TextView>(R.id.ai_question).text = question
        findViewById<TextView>(R.id.ai_answer).text = context.getString(R.string.ai_answer, answer)
        findViewById<View>(R.id.ai_use_equals).setOnClickListener {
            dismiss()
            useEquals()
        }
        findViewById<View>(R.id.ai_poem).setOnClickListener { showPoem() }
    }

    private fun showPoem() {
        findViewById<TextView>(R.id.ai_answer).text = context.getString(R.string.ai_poem, answer)
        findViewById<Button>(R.id.ai_poem).apply {
            setText(R.string.ai_close)
            setOnClickListener { dismiss() }
        }
    }
}
