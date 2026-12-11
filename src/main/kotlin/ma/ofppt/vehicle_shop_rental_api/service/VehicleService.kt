package ma.ofppt.vehicle_shop_rental_api.service

import ma.ofppt.vehicle_shop_rental_api.entity.Vehicle
import ma.ofppt.vehicle_shop_rental_api.repository.VehicleRepository
import org.springframework.stereotype.Service

@Service
class VehicleService(
    private val vehicleRepository: VehicleRepository){
    fun getAllVehicles(): List<Vehicle> {
        return vehicleRepository.findAll()
    }
    fun getVehicleById(id: Long): Vehicle? {
        return vehicleRepository.findById(id).orElse(null)
    }
    fun saveVehicle(vehicle: Vehicle): Vehicle {
        return vehicleRepository.save(vehicle)
    }
    fun deleteVehicle(id: Long) {
        vehicleRepository.deleteById(id)
    }
}
