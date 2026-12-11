package ma.ofppt.vehicle_shop_rental_api.controller

import ma.ofppt.vehicle_shop_rental_api.entity.Order
import ma.ofppt.vehicle_shop_rental_api.service.OrderService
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
@RequestMapping("/api/orders")
class OrderController(
    private val orderService: OrderService
){
    @GetMapping
    fun getAllOrders(): List<Order> {
        return orderService.getAllOrders()
    }
    @GetMapping("/{id}")
    fun getOrderById(@PathVariable id: Long): ResponseEntity<Order> {
        val order = orderService.getOrderById(id)

        return if (order != null) {
            ResponseEntity.ok(order)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @PostMapping
    fun saveOrder(@RequestBody order: Order): ResponseEntity<Order> {
        val savedOrder = orderService.saveOrder(order)
        return ResponseEntity.status(201).body(savedOrder)
    }
    @PutMapping("/{id}")
    fun updateOrder(
        @PathVariable id: Long,
        @RequestBody order: Order
    ): ResponseEntity<Order> {
        val existingOrder = orderService.getOrderById(id)
        return if (existingOrder != null) {
            order.id = id
            ResponseEntity.ok(orderService.saveOrder(order))
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @DeleteMapping("/{id}")
    fun deleteOrder(@PathVariable id: Long): ResponseEntity<Void> {
        val existingOrder = orderService.getOrderById(id)
        return if (existingOrder != null) {
            orderService.deleteOrder(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}