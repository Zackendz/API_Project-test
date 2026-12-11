package ma.ofppt.vehicle_shop_rental_api.service

import ma.ofppt.vehicle_shop_rental_api.entity.OrderDetail
import ma.ofppt.vehicle_shop_rental_api.repository.OrderDetailRepository
import org.springframework.stereotype.Service

@Service
class OrderDetailService(
    private val orderDetailRepository: OrderDetailRepository
) {
    fun getAllOrderDetails(): List<OrderDetail> {
        return orderDetailRepository.findAll()
    }
    fun getOrderDetailById(id: Long): OrderDetail? {
        return orderDetailRepository.findById(id).orElse(null)
    }
    fun saveOrderDetail(orderDetail: OrderDetail): OrderDetail {
        return orderDetailRepository.save(orderDetail)
    }
    fun deleteOrderDetail(id: Long) {
        orderDetailRepository.deleteById(id)
    }
}
