package ma.ofppt.vehicle_shop_rental_api.repository

import ma.ofppt.vehicle_shop_rental_api.entity.Cart
import org.springframework.data.jpa.repository.JpaRepository

interface CartRepository : JpaRepository<Cart, Long>
