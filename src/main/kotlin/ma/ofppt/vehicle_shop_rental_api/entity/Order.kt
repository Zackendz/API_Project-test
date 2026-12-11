
package ma.ofppt.vehicle_shop_rental_api.entity

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.ManyToOne
import jakarta.persistence.JoinColumn
import java.math.BigDecimal
import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.OneToMany
import jakarta.persistence.Table

@Entity
@Table(name = "orders")
class Order(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var orderDate: String = "",
    var totalPrice: BigDecimal = BigDecimal.ZERO,
    var status: String = "",
    @ManyToOne      //N-1
    @JoinColumn(name = "user_id")       //foreign key(user_id)
    var user: User? = null,
    @JsonIgnore     //ignoring the property
    @OneToMany(mappedBy = "order")      //1-N
    var orderDetails: MutableList<OrderDetail> = mutableListOf()
)
