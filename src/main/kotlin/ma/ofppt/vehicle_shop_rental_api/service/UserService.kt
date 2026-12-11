package ma.ofppt.vehicle_shop_rental_api.service

import ma.ofppt.vehicle_shop_rental_api.entity.User
import ma.ofppt.vehicle_shop_rental_api.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository){
    fun getAllUsers(): List<User> {
        return userRepository.findAll()
    }
    fun getUserById(id: Long): User? {
        return userRepository.findById(id).orElse(null)
    }
    fun saveUser(user: User): User {
        return userRepository.save(user)
    }
    fun deleteUser(id: Long) {
        userRepository.deleteById(id)
    }
}
