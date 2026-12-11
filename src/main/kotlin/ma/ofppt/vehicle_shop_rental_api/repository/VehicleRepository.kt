package ma.ofppt.vehicle_shop_rental_api.repository

import ma.ofppt.vehicle_shop_rental_api.entity.Vehicle
import org.springframework.data.jpa.repository.JpaRepository

interface VehicleRepository : JpaRepository<Vehicle, Long>
