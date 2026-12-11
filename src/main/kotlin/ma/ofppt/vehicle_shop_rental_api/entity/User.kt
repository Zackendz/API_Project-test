package ma.ofppt.vehicle_shop_rental_api.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany

@Entity
class User(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var name: String = "",
    var email: String = "",
    @JsonIgnore     // ignore this property(password) when converting to JSON
    var password: String = "",
    var role: String = "",
    @JsonIgnore
    @OneToMany(mappedBy = "user")       //1-N
    var carts: MutableList<Cart> = mutableListOf(),
    @JsonIgnore
    @OneToMany(mappedBy = "user")       //1-N
    var orders: MutableList<Order> = mutableListOf(),
    @JsonIgnore
    @OneToMany(mappedBy = "user")       //1-N
    var rentals: MutableList<Rental> = mutableListOf()
)
