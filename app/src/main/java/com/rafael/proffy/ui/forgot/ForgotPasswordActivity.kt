package com.rafael.proffy.ui.forgot

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.util.Patterns
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import com.rafael.proffy.R
import com.rafael.proffy.databinding.ActivityForgotPasswordBinding
import com.rafael.proffy.ui.finallyComponent.FinallyActivity

class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var binding: ActivityForgotPasswordBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityForgotPasswordBinding.inflate(layoutInflater)
        val view = binding.root

        setContentView(view)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        val textInputEmail = binding.textInputEditEmail
        val buttonSend = binding.buttonSend
        val buttonGoBack = binding.buttonGoBack

        val enabledButtonColor = ContextCompat.getColor(this, R.color.green)
        val disabledButtonColor = ContextCompat.getColor(this, R.color.shape_disable)

        textInputEmail.addTextChangedListener { text ->
            val email = text?.toString()?.trim() ?: ""
            val validEmail = isValidEmail(email)

            binding.textInputLayoutEmail.error =
                if (email.isNotEmpty() && !validEmail) {
                    getString(R.string.forgot_email_error)
                } else {
                    null
                }

            setButtonState(validEmail, enabledButtonColor, disabledButtonColor)
        }

        buttonGoBack.setOnClickListener {
            finish()
        }

        buttonSend.setOnClickListener {
            if (isValidEmail(textInputEmail.text?.toString()?.trim() ?: "")) {
                sendRecoveryConfirmation()
            }
        }
    }

    private fun isValidEmail(email: String): Boolean {
        return email.isNotEmpty() &&
                Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun setButtonState(
        enabled: Boolean,
        enabledColor: Int,
        disabledColor: Int
    ) {
        binding.buttonSend.isEnabled = enabled

        val color = if (enabled) enabledColor else disabledColor
        binding.buttonSend.backgroundTintList = ColorStateList.valueOf(color)

        val textColor = if (enabled) {
            ContextCompat.getColor(this, R.color.shape_01_white)
        } else {
            ContextCompat.getColor(this, R.color.text_complement)
        }

        binding.buttonSend.setTextColor(textColor)

        binding.buttonSend.text = if (enabled) {
            getString(R.string.forgot_button_send)
        } else {
            getString(R.string.forgot_button_initial)
        }
    }

    private fun sendRecoveryConfirmation() {
        val intent = Intent(this, FinallyActivity::class.java)

        intent.putExtra(
            "textViewTitleFinally",
            getString(R.string.forgot_finally_title)
        )

        intent.putExtra(
            "textViewSubtitleFinally",
            getString(R.string.forgot_finally_subtitle)
        )

        intent.putExtra(
            "titleButton",
            getString(R.string.forgot_finally_button)
        )

        startActivity(intent)
        finish()
    }
}
