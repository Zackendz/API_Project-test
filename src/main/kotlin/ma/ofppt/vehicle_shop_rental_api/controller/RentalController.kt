package ma.ofppt.vehicle_shop_rental_api.controller

import ma.ofppt.vehicle_shop_rental_api.entity.Rental
import ma.ofppt.vehicle_shop_rental_api.service.RentalService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/rentals")
class RentalController(
    private val rentalService: RentalService
){
    @GetMapping
    fun getAllRentals(): List<Rental> {
        return rentalService.getAllRentals()
    }
    @GetMapping("/{id}")
    fun getRentalById(@PathVariable id: Long): ResponseEntity<Rental> {
        val rental = rentalService.getRentalById(id)
        return if (rental != null) {
            ResponseEntity.ok(rental)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @PostMapping
    fun saveRental(@RequestBody rental: Rental): ResponseEntity<Rental> {
        val savedRental = rentalService.saveRental(rental)
        return ResponseEntity.status(201).body(savedRental)
    }
    @PutMapping("/{id}")
    fun updateRental(
        @PathVariable id: Long,
        @RequestBody rental: Rental
    ): ResponseEntity<Rental> {
        val existingRental = rentalService.getRentalById(id)
        return if (existingRental != null) {
            rental.id = id
            ResponseEntity.ok(rentalService.saveRental(rental))
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @DeleteMapping("/{id}")
    fun deleteRental(@PathVariable id: Long): ResponseEntity<Void> {
        val existingRental = rentalService.getRentalById(id)
        return if (existingRental != null) {
            rentalService.deleteRental(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}