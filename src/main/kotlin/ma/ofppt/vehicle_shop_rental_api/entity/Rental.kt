
package ma.ofppt.vehicle_shop_rental_api.entity

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.ManyToOne
import jakarta.persistence.JoinColumn
import java.math.BigDecimal

@Entity
class Rental(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var startDate: String = "",
    var endDate: String = "",
    var totalPrice: BigDecimal = BigDecimal.ZERO,
    var status: String = "",
    @ManyToOne      //N-1
    @JoinColumn(name = "user_id")       //foreign key(user_id)
    var user: User? = null,
    @ManyToOne      //N-1
    @JoinColumn(name = "vehicle_id")        //foreign key(vehicle_id)
    var vehicle: Vehicle? = null
)
