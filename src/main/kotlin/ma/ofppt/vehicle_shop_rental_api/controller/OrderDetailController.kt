package ma.ofppt.vehicle_shop_rental_api.controller

import ma.ofppt.vehicle_shop_rental_api.entity.OrderDetail
import ma.ofppt.vehicle_shop_rental_api.service.OrderDetailService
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
@RequestMapping("/api/order-details")
class OrderDetailController(
    private val orderDetailService: OrderDetailService
){
    @GetMapping
    fun getAllOrderDetails(): List<OrderDetail> {
        return orderDetailService.getAllOrderDetails()
    }
    @GetMapping("/{id}")
    fun getOrderDetailById(@PathVariable id: Long): ResponseEntity<OrderDetail> {
        val orderDetail = orderDetailService.getOrderDetailById(id)
        return if (orderDetail != null) {
            ResponseEntity.ok(orderDetail)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @PostMapping
    fun saveOrderDetail(@RequestBody orderDetail: OrderDetail): ResponseEntity<OrderDetail> {
        val savedOrderDetail = orderDetailService.saveOrderDetail(orderDetail)
        return ResponseEntity.status(201).body(savedOrderDetail)
    }
    @PutMapping("/{id}")
    fun updateOrderDetail(
        @PathVariable id: Long,
        @RequestBody orderDetail: OrderDetail
    ): ResponseEntity<OrderDetail> {
        val existingOrderDetail = orderDetailService.getOrderDetailById(id)
        return if (existingOrderDetail != null) {
            orderDetail.id = id
            ResponseEntity.ok(orderDetailService.saveOrderDetail(orderDetail))
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @DeleteMapping("/{id}")
    fun deleteOrderDetail(@PathVariable id: Long): ResponseEntity<Void> {
        val existingOrderDetail = orderDetailService.getOrderDetailById(id)
        return if (existingOrderDetail != null) {
            orderDetailService.deleteOrderDetail(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}