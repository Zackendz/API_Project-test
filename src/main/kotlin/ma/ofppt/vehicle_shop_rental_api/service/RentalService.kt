package ma.ofppt.vehicle_shop_rental_api.service

import ma.ofppt.vehicle_shop_rental_api.entity.Rental
import ma.ofppt.vehicle_shop_rental_api.repository.RentalRepository
import org.springframework.stereotype.Service

@Service
class RentalService(
    private val rentalRepository: RentalRepository){
    fun getAllRentals(): List<Rental> {
        return rentalRepository.findAll()
    }
    fun getRentalById(id: Long): Rental? {
        return rentalRepository.findById(id).orElse(null)
    }
    fun saveRental(rental: Rental): Rental {
        return rentalRepository.save(rental)
    }
    fun deleteRental(id: Long) {
        rentalRepository.deleteById(id)
    }
}
