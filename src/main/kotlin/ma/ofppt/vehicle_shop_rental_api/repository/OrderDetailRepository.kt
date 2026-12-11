package ma.ofppt.vehicle_shop_rental_api.repository

import ma.ofppt.vehicle_shop_rental_api.entity.OrderDetail
import org.springframework.data.jpa.repository.JpaRepository

interface OrderDetailRepository : JpaRepository<OrderDetail, Long>
