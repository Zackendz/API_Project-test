
package ma.ofppt.vehicle_shop_rental_api.service

import ma.ofppt.vehicle_shop_rental_api.entity.Category
import ma.ofppt.vehicle_shop_rental_api.repository.CategoryRepository
import org.springframework.stereotype.Service

@Service
class CategoryService(
    private val categoryRepository: CategoryRepository){
    fun getAllCategories(): List<Category> {
        return categoryRepository.findAll()
    }
    fun getCategoryById(id: Long): Category? {
        return categoryRepository.findById(id).orElse(null)
    }
    fun saveCategory(category: Category): Category {
        return categoryRepository.save(category)
    }
    fun deleteCategory(id: Long) {
        categoryRepository.deleteById(id)
    }
}
