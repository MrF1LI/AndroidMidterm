package ge.btu.midterm

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProductActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_PRICE = "EXTRA_PRICE"
    }

    private val productPrice = 120

    private lateinit var textViewPrice: TextView
    private lateinit var buttonAddToCart: AppCompatButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_product)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        init()
        registerListeners()
    }

    private fun init() {
        textViewPrice = findViewById(R.id.text_view_price)
        buttonAddToCart = findViewById(R.id.button_add_to_cart)

        textViewPrice.text = "$productPrice$"
    }

    private fun registerListeners() {
        buttonAddToCart.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java)
            intent.putExtra(EXTRA_PRICE, productPrice)
            startActivity(intent)
        }
    }
}
