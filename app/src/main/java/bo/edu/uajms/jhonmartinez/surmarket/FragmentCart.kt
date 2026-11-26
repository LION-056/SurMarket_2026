package bo.edu.uajms.jhonmartinez.surmarket

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import bo.edu.uajms.jhonmartinez.surmarket.models.CartItem
import bo.edu.uajms.jhonmartinez.surmarket.models.product

class FragmentCart : Fragment() {
    private lateinit var RCV_FRGCart_CartList: RecyclerView
    private lateinit var TXV_FRGCart_SubtotalValue: TextView
    private lateinit var TXV_FRGCart_ShippingValue: TextView
    private lateinit var TXV_FRGCart_TotalValue: TextView
    private lateinit var BTN_FRGCart_FinishPurchase: Button

    private lateinit var adapterCart: AdapterCart

    private val cartList = mutableListOf<CartItem>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_cart, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initializeViews(view)
        configureListeners()
        loadSampleCart()
        configureRecyclerView()
        updateSummary()
    }

    private fun initializeViews(view: View) {
        RCV_FRGCart_CartList = view.findViewById(R.id.RCV_FRGCart_CartList)
        TXV_FRGCart_SubtotalValue = view.findViewById(R.id.TXV_FRGCart_SubtotalValue)
        TXV_FRGCart_ShippingValue = view.findViewById(R.id.TXV_FRGCart_ShippingValue)
        TXV_FRGCart_TotalValue = view.findViewById(R.id.TXV_FRGCart_TotalValue)
        BTN_FRGCart_FinishPurchase = view.findViewById(R.id.BTN_FRGCart_FinishPurchase)
    }

    private fun configureListeners() {
        BTN_FRGCart_FinishPurchase.setOnClickListener {
            showToast(getString(R.string.toastThanks))
        }
    }

    private fun configureRecyclerView() {
        adapterCart = AdapterCart(
            cartList = cartList,
            clickOnPlus = { showToast(getString(R.string.toastPlus)) },
            clickOnMinus = { showToast(getString(R.string.toastMinus)) }
        )
        RCV_FRGCart_CartList.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = adapterCart
        }
    }

    private fun loadSampleCart() {
        val cartSample = listOf(
            CartItem(
                product(
                    id = 1,
                    name = "Té Verde Mate",
                    category = "Alimentos",
                    price = 4.99,
                    imageUrl = "",
                    description = "Té verde con mate",
                    availabel = true,
                    stock = 10
                ),
                quantity = 1
            ),
            CartItem(
                product(
                    id = 2,
                    name = "Fideo",
                    category = "Alimentos",
                    price = 2.50,
                    imageUrl = "",
                    description = "Fideo tallarín",
                    availabel = true,
                    stock = 10
                ),
                quantity = 2
            ),
            CartItem(
                product(
                    id = 3,
                    name = "Dulce de Leche",
                    category = "Alimentos",
                    price = 3.75,
                    imageUrl = "",
                    description = "Dulce de leche artesanal",
                    availabel = true,
                    stock = 10
                ),
                quantity = 1
            )
        )
        cartList.addAll(cartSample)
    }

    private fun updateSummary() {
        val subtotal = cartList.sumOf { it.product.price * it.quantity }
        val total = subtotal + SHIPPING_COST
        TXV_FRGCart_SubtotalValue.text = getString(R.string.cart_amount, subtotal)
        TXV_FRGCart_ShippingValue.text = getString(R.string.cart_amount, SHIPPING_COST)
        TXV_FRGCart_TotalValue.text = getString(R.string.cart_amount, total)
    }

    private fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    private companion object {
        const val SHIPPING_COST = 0.0
    }
}