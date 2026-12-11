package ma.ofppt.vehicle_shop_rental_api.repository

import ma.ofppt.vehicle_shop_rental_api.entity.CartItem
import org.springframework.data.jpa.repository.JpaRepository

interface CartItemRepository : JpaRepository<CartItem, Long>
