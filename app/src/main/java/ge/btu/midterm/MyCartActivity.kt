package ge.btu.midterm

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MyCartActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_PRICE = "EXTRA_PRICE"
    }

    private var pricePerUnit: Int = 0
    private var quantity: Int = 1

    private lateinit var textViewProductName: TextView
    private lateinit var textViewProductPrice: TextView
    private lateinit var buttonMinus: ImageView
    private lateinit var buttonPlus: ImageView
    private lateinit var textViewQuantity: TextView
    private lateinit var textViewTotalAmount: TextView
    private lateinit var textViewSubtotal: TextView
    private lateinit var buttonPlaceOrder: AppCompatButton
    private lateinit var buttonGoBack: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_my_cart)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        init()
        registerListeners()
    }

    private fun init() {
        textViewProductName = findViewById(R.id.text_view_product_name)
        textViewProductPrice = findViewById(R.id.text_view_product_price)
        buttonMinus = findViewById(R.id.button_minus)
        buttonPlus = findViewById(R.id.button_plus)
        textViewQuantity = findViewById(R.id.text_view_quantity)
        textViewTotalAmount = findViewById(R.id.text_view_total_amount)
        textViewSubtotal = findViewById(R.id.text_view_subtotal)
        buttonPlaceOrder = findViewById(R.id.button_place_order)
        buttonGoBack = findViewById(R.id.button_go_back)

        pricePerUnit = intent?.getIntExtra(EXTRA_PRICE, 0) ?: 0
        if (pricePerUnit <= 0) {
            Toast.makeText(this, "No product price provided. Defaulting to 120.", Toast.LENGTH_SHORT).show()
            pricePerUnit = 120
        }

        textViewProductPrice.text = "$pricePerUnit$"
        textViewQuantity.text = quantity.toString()
        textViewSubtotal.text = "Subtotal ($quantity item)"
        updateTotal(textViewTotalAmount)
    }

    private fun registerListeners() {
        buttonPlus.setOnClickListener {
            quantity += 1
            textViewQuantity.text = quantity.toString()
            textViewSubtotal.text = "Subtotal ($quantity item)"
            updateTotal(textViewTotalAmount)
        }

        buttonMinus.setOnClickListener {
            if (quantity > 1) {
                quantity -= 1
                textViewQuantity.text = quantity.toString()
                textViewSubtotal.text = "Subtotal ($quantity item)"
                updateTotal(textViewTotalAmount)
            }
        }

        buttonPlaceOrder.setOnClickListener {
            val intent = Intent(this, PaymentSuccessfulActivity::class.java)
            intent.putExtra("EXTRA_ORDER_TOTAL", pricePerUnit * quantity)
            startActivity(intent)
            finish()
        }

        buttonGoBack.setOnClickListener {
            this.finish()
        }
    }

    private fun updateTotal(textViewTotal: TextView) {
        val total = pricePerUnit * quantity
        textViewTotal.text = "$total$"
    }
}
