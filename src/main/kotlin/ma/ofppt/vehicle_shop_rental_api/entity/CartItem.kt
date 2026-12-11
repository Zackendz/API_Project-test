package ma.ofppt.vehicle_shop_rental_api.entity

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.ManyToOne
import jakarta.persistence.JoinColumn

@Entity
class CartItem(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var quantity: Int = 1,
    @ManyToOne      //N-1
    @JoinColumn(name = "cart_id")   //foreign key(cart_id)
    var cart: Cart? = null,
    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    var vehicle: Vehicle? = null
)
