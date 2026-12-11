package ma.ofppt.vehicle_shop_rental_api.service

import ma.ofppt.vehicle_shop_rental_api.entity.Cart
import ma.ofppt.vehicle_shop_rental_api.repository.CartRepository
import org.springframework.stereotype.Service

@Service
class CartService(
    private val cartRepository: CartRepository){
    fun getAllCarts(): List<Cart> {
        return cartRepository.findAll()
    }
    fun getCartById(id: Long): Cart? {
        return cartRepository.findById(id).orElse(null)
    }
    fun saveCart(cart: Cart): Cart {
        return cartRepository.save(cart)
    }
    fun deleteCart(id: Long) {
        cartRepository.deleteById(id)
    }
}
