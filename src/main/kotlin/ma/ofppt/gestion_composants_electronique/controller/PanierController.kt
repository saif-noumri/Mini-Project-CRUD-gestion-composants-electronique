package ma.ofppt.gestion_composants_electronique.controller

import ma.ofppt.gestion_composants_electronique.entity.Panier
import ma.ofppt.gestion_composants_electronique.service.PanierService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/paniers")
class PanierController(private val service: PanierService) {

    @GetMapping
    fun getAll() = service.getAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Panier> {
        val panier = service.getById(id)
        if (panier == null) {
            return ResponseEntity.status(404).build()
        }
        return ResponseEntity.status(200).body(panier)
    }

    @PostMapping
    fun add(@RequestBody panier: Panier): ResponseEntity<Panier> {
        return ResponseEntity.status(201).body(service.add(panier))
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody panier: Panier): ResponseEntity<Panier> {
        if (service.getById(id) == null) {
            return ResponseEntity.status(404).build()
        }
        return ResponseEntity.status(200).body(service.update(id, panier))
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