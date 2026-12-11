package ma.ofppt.vehicle_shop_rental_api.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.OneToMany
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.ManyToOne
import jakarta.persistence.JoinColumn

@Entity
class Cart(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var createdAt: String = "",
    var status: String = "",
    @ManyToOne      //N-1
    @JoinColumn(name = "user_id")       //foreign key(user_id)
    var user: User? = null,
    @JsonIgnore     //ignoring the property
    @OneToMany(mappedBy = "cart")       //1-N
    var items: MutableList<CartItem> = mutableListOf()
)
