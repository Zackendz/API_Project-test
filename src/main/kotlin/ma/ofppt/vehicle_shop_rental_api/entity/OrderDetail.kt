
package ma.ofppt.vehicle_shop_rental_api.entity

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.ManyToOne
import jakarta.persistence.JoinColumn
import java.math.BigDecimal

@Entity
class OrderDetail(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var quantity: Int = 1,
    var unitPrice: BigDecimal = BigDecimal.ZERO,
    @ManyToOne      //N-1
    @JoinColumn(name = "order_id")      //foreign key(order_id)
    var order: Order? = null,
    @ManyToOne      //N-1
    @JoinColumn(name = "vehicle_id")        //foreign key(vehicle_id)
    var vehicle: Vehicle? = null
)
