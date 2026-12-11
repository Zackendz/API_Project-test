package ma.ofppt.vehicle_shop_rental_api.controller

import ma.ofppt.vehicle_shop_rental_api.entity.Cart
import ma.ofppt.vehicle_shop_rental_api.service.CartService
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
@RequestMapping("/api/carts")
class CartController(
    private val cartService: CartService
){
    @GetMapping
    fun getAllCarts(): List<Cart> {
        return cartService.getAllCarts()
    }
    @GetMapping("/{id}")
    fun getCartById(@PathVariable id: Long): ResponseEntity<Cart> {
        val cart = cartService.getCartById(id)
        return if (cart != null) {
            ResponseEntity.ok(cart)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @PostMapping
    fun saveCart(@RequestBody cart: Cart): ResponseEntity<Cart> {
        val savedCart = cartService.saveCart(cart)
        return ResponseEntity.status(201).body(savedCart)
    }
    @PutMapping("/{id}")
    fun updateCart(
        @PathVariable id: Long,
        @RequestBody cart: Cart
    ): ResponseEntity<Cart> {
        val existingCart = cartService.getCartById(id)
        return if (existingCart != null) {
            cart.id = id
            ResponseEntity.ok(cartService.saveCart(cart))
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @DeleteMapping("/{id}")
    fun deleteCart(@PathVariable id: Long): ResponseEntity<Void> {
        val existingCart = cartService.getCartById(id)
        return if (existingCart != null) {
            cartService.deleteCart(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}