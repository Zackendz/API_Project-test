package ma.ofppt.vehicle_shop_rental_api.controller

import ma.ofppt.vehicle_shop_rental_api.service.CategoryService
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.RequestMapping
import ma.ofppt.vehicle_shop_rental_api.entity.Category
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.http.ResponseEntity

@RestController
@RequestMapping("/api/categories")
class CategoryController(
    private val categoryService: CategoryService
){
    @GetMapping
    fun getAllCategories(): List<Category> {
        return categoryService.getAllCategories()
    }
    @GetMapping("/{id}")
    fun getCategoryById(@PathVariable id: Long): ResponseEntity<Category> {
        val category = categoryService.getCategoryById(id)
        return if (category != null) {
            ResponseEntity.ok(category)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @PostMapping
    fun saveCategory(@RequestBody category: Category): ResponseEntity<Category> {
        val savedCategory = categoryService.saveCategory(category)
        return ResponseEntity.status(201).body(savedCategory)
    }
    @PutMapping("/{id}")
    fun updateCategory(
        @PathVariable id: Long,
        @RequestBody category: Category
    ): ResponseEntity<Category> {
        val existingCategory = categoryService.getCategoryById(id)
        return if (existingCategory != null) {
            category.id = id
            ResponseEntity.ok(categoryService.saveCategory(category))
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @DeleteMapping("/{id}")
    fun deleteCategory(@PathVariable id: Long): ResponseEntity<Void> {
        val existingCategory = categoryService.getCategoryById(id)
        return if (existingCategory != null) {
            categoryService.deleteCategory(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}