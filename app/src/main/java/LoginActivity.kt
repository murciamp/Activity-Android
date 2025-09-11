import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val actionPasswordReset = findViewById<TextView>(R.id.action_password_reset)

        actionPasswordReset.setOnClickListener {
            val intent = Intent(this, PasswordActiviy::class.java)
            startActivity(intent)
            finish()
        }

        val sign_up_text = findViewById<TextView>(R.id.sing_up_text)

        sign_up_text.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
            finish()
        }
}