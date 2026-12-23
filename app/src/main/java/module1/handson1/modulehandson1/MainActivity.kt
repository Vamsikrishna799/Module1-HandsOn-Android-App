package module1.handson1.modulehandson1

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var tapCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvTapCount = findViewById<TextView>(R.id.tvTapCount)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPhone = findViewById<EditText>(R.id.etPhone)

        fun playgroundButton(id: Int, label: String) {
            findViewById<Button>(id).setOnClickListener {
                tapCount++
                tvTapCount.text = "Button taps: $tapCount"
                Toast.makeText(this, "$label clicked", Toast.LENGTH_SHORT).show()
            }
        }

        playgroundButton(R.id.btnViolet, "Violet Primary")
        playgroundButton(R.id.btnEmerald, "Emerald Success")
        playgroundButton(R.id.btnPink, "Pink Creative")
        playgroundButton(R.id.btnTeal, "Teal Fresh")

        findViewById<Button>(R.id.btnValidate).setOnClickListener {
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val phone = etPhone.text.toString().trim()

            when {
                name.length < 3 -> {
                    etName.error = "Enter your full name"
                    etName.requestFocus()
                }
                !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                    etEmail.error = "Enter a valid email"
                    etEmail.requestFocus()
                }
                phone.length != 10 || !phone.all { it.isDigit() } -> {
                    etPhone.error = "Enter a 10-digit phone number"
                    etPhone.requestFocus()
                }
                else -> {
                    tvResult.text = "Welcome, $name!\n$email\n+91 $phone"
                    Toast.makeText(this, "Details are valid", Toast.LENGTH_SHORT).show()
                }
            }
        }

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            etName.text.clear()
            etEmail.text.clear()
            etPhone.text.clear()
            tvResult.text = "Your result will appear here"
            etName.requestFocus()
        }
    }
}