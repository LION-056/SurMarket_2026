package bo.edu.uajms.jhonmartinez.surmarket

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import bo.edu.uajms.jhonmartinez.surmarket.models.CartItem

class AdapterCart(
    private val cartList: List<CartItem>,
    private val clickOnPlus: (CartItem) -> Unit,
    private val clickOnMinus: (CartItem) -> Unit
) : RecyclerView.Adapter<AdapterCart.ViewHolderCart>() {
    //======================================
    class ViewHolderCart(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val IMV_ITCart_ProductImage: ImageView = itemView.findViewById(R.id.IMV_ITCart_ProductImage)
        val TXV_ITCart_ProductName: TextView = itemView.findViewById(R.id.TXV_ITCart_ProductName)
        val TXV_ITCart_UnitPrice: TextView = itemView.findViewById(R.id.TXV_ITCart_UnitPrice)
        val TXV_ITCart_Subtotal: TextView = itemView.findViewById(R.id.TXV_ITCart_Subtotal)
        val TXV_ITCart_Quantity: TextView = itemView.findViewById(R.id.TXV_ITCart_Quantity)
        val IMV_ITCart_Minus: ImageView = itemView.findViewById(R.id.IMV_ITCart_Minus)
        val IMV_ITCart_Plus: ImageView = itemView.findViewById(R.id.IMV_ITCart_Plus)
    }
    //======================================
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolderCart {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return ViewHolderCart(view)
    }

    override fun onBindViewHolder(holder: ViewHolderCart, position: Int) {
        val cartItem = cartList[position]
        val context = holder.itemView.context
        val subtotal = cartItem.product.price * cartItem.quantity

        holder.IMV_ITCart_ProductImage.setImageResource(R.drawable.ic_coffee)
        holder.TXV_ITCart_ProductName.text = cartItem.product.name
        holder.TXV_ITCart_UnitPrice.text = context.getString(R.string.ITCart_TXVUnitPrice, cartItem.product.price)
        holder.TXV_ITCart_Subtotal.text = context.getString(R.string.cart_amount, subtotal)
        holder.TXV_ITCart_Quantity.text = cartItem.quantity.toString()

        holder.IMV_ITCart_Plus.setOnClickListener { clickOnPlus(cartItem) }
        holder.IMV_ITCart_Minus.setOnClickListener { clickOnMinus(cartItem) }
    }

    override fun getItemCount(): Int {
        return cartList.size
    }
}