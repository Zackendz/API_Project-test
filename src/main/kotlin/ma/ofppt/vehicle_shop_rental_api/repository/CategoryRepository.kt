
package ma.ofppt.vehicle_shop_rental_api.repository

import ma.ofppt.vehicle_shop_rental_api.entity.Category
import org.springframework.data.jpa.repository.JpaRepository

interface CategoryRepository : JpaRepository<Category, Long>
