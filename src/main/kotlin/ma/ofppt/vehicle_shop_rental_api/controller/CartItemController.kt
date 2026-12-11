package ma.ofppt.vehicle_shop_rental_api.controller

import ma.ofppt.vehicle_shop_rental_api.entity.CartItem
import ma.ofppt.vehicle_shop_rental_api.service.CartItemService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/cart-items")
class CartItemController(
    private val cartItemService: CartItemService
){
    @GetMapping
    fun getAllCartItems(): List<CartItem> {
        return cartItemService.getAllCartItems()
    }
    @GetMapping("/{id}")
    fun getCartItemById(@PathVariable id: Long): ResponseEntity<CartItem> {
        val cartItem = cartItemService.getCartItemById(id)

        return if (cartItem != null) {
            ResponseEntity.ok(cartItem)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @PostMapping
    fun saveCartItem(@RequestBody cartItem: CartItem): ResponseEntity<CartItem> {
        val savedCartItem = cartItemService.saveCartItem(cartItem)
        return ResponseEntity.status(201).body(savedCartItem)
    }
    @PutMapping("/{id}")
    fun updateCartItem(
        @PathVariable id: Long,
        @RequestBody cartItem: CartItem
    ): ResponseEntity<CartItem> {
        val existingCartItem = cartItemService.getCartItemById(id)
        return if (existingCartItem != null) {
            cartItem.id = id
            ResponseEntity.ok(cartItemService.saveCartItem(cartItem))
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @DeleteMapping("/{id}")
    fun deleteCartItem(@PathVariable id: Long): ResponseEntity<Void> {
        val existingCartItem = cartItemService.getCartItemById(id)
        return if (existingCartItem != null) {
            cartItemService.deleteCartItem(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}