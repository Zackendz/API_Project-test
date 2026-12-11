
package ma.ofppt.vehicle_shop_rental_api.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany

@Entity
class Category(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var name: String = "",
    var description: String = "",
    @JsonIgnore
    @OneToMany(mappedBy = "category") // 1-N
    var vehicles: MutableList<Vehicle> = mutableListOf()
)
