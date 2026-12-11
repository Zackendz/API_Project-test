package ma.ofppt.vehicle_shop_rental_api.service

import ma.ofppt.vehicle_shop_rental_api.entity.CartItem
import ma.ofppt.vehicle_shop_rental_api.repository.CartItemRepository
import org.springframework.stereotype.Service

@Service
class CartItemService(
    private val cartItemRepository: CartItemRepository){
    fun getAllCartItems(): List<CartItem> {
        return cartItemRepository.findAll()
    }
    fun getCartItemById(id: Long): CartItem? {
        return cartItemRepository.findById(id).orElse(null)
    }
    fun saveCartItem(cartItem: CartItem): CartItem {
        return cartItemRepository.save(cartItem)
    }
    fun deleteCartItem(id: Long) {
        cartItemRepository.deleteById(id)
    }
}
