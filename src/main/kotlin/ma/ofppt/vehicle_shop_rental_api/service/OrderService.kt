package ma.ofppt.vehicle_shop_rental_api.service

import ma.ofppt.vehicle_shop_rental_api.entity.Order
import ma.ofppt.vehicle_shop_rental_api.repository.OrderRepository
import org.springframework.stereotype.Service

@Service
class OrderService(
    private val orderRepository: OrderRepository){
    fun getAllOrders(): List<Order> {
        return orderRepository.findAll()
    }
    fun getOrderById(id: Long): Order? {
        return orderRepository.findById(id).orElse(null)
    }
    fun saveOrder(order: Order): Order {
        return orderRepository.save(order)
    }
    fun deleteOrder(id: Long) {
        orderRepository.deleteById(id)
    }
}
