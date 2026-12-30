package ma.ofppt.gestion_composants_electronique.controller

import ma.ofppt.gestion_composants_electronique.entity.Produit
import ma.ofppt.gestion_composants_electronique.service.ProduitService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/produits")
class ProduitController(private val service: ProduitService) {

    @GetMapping
    fun getAll() = service.getAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Produit> {
        val produit = service.getById(id)
        if (produit == null) {
            return ResponseEntity.status(404).build()
        }
        return ResponseEntity.status(200).body(produit)
    }

    @PostMapping
    fun add(@RequestBody produit: Produit): ResponseEntity<Produit> {
        return ResponseEntity.status(201).body(service.add(produit))
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody produit: Produit): ResponseEntity<Produit> {
        if (service.getById(id) == null) {
            return ResponseEntity.status(404).build()
        }
        return ResponseEntity.status(200).body(service.update(id, produit))
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        if (service.getById(id) == null) {
            return ResponseEntity.status(404).build()
        }
        service.delete(id)
        return ResponseEntity.status(200).build()
    }
}