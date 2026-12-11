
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
import jakarta.persistence.Column
@Entity
class Vehicle(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var brand: String = "",
    var model: String = "",
    var year: Int = 0,
    @Column(name = "vehicle_condition")
    var condition: String = "",
    var price: BigDecimal = BigDecimal.ZERO,    // long and double => BigDecimal
    var quantity: Int = 0,
    var description: String = "",
    var image: String = "",
    @ManyToOne      //N-1
    @JoinColumn(name = "category_id")       //foreign key(category_id)
    var category: Category? = null,
    @JsonIgnore     //ignoring the property
    @OneToMany(mappedBy = "vehicle")        //1-N
    var cartItems: MutableList<CartItem> = mutableListOf()
)
