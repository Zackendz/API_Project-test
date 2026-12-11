package ma.ofppt.vehicle_shop_rental_api.controller

import ma.ofppt.vehicle_shop_rental_api.entity.Vehicle
import ma.ofppt.vehicle_shop_rental_api.service.VehicleService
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
@RequestMapping("/api/vehicles")
class VehicleController(
    private val vehicleService: VehicleService
){
    @GetMapping
    fun getAllVehicles(): List<Vehicle> {
        return vehicleService.getAllVehicles()
    }
    @GetMapping("/{id}")
    fun getVehicleById(@PathVariable id: Long): ResponseEntity<Vehicle> {
        val vehicle = vehicleService.getVehicleById(id)
        return if (vehicle != null) {
            ResponseEntity.ok(vehicle)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @PostMapping
    fun saveVehicle(@RequestBody vehicle: Vehicle): ResponseEntity<Vehicle> {
        val savedVehicle = vehicleService.saveVehicle(vehicle)
        return ResponseEntity.status(201).body(savedVehicle)
    }
    @PutMapping("/{id}")
    fun updateVehicle(
        @PathVariable id: Long,
        @RequestBody vehicle: Vehicle
    ): ResponseEntity<Vehicle> {
        val existingVehicle = vehicleService.getVehicleById(id)
        return if (existingVehicle != null) {
            vehicle.id = id
            ResponseEntity.ok(vehicleService.saveVehicle(vehicle))
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @DeleteMapping("/{id}")
    fun deleteVehicle(@PathVariable id: Long): ResponseEntity<Void> {
        val existingVehicle = vehicleService.getVehicleById(id)
        return if (existingVehicle != null) {
            vehicleService.deleteVehicle(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}