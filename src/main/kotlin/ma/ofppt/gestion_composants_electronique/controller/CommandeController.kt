package ma.ofppt.gestion_composants_electronique.controller

import ma.ofppt.gestion_composants_electronique.entity.Commande
import ma.ofppt.gestion_composants_electronique.service.CommandeService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/commandes")
class CommandeController(private val service: CommandeService) {

    @GetMapping
    fun getAll() = service.getAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Commande> {
        val commande = service.getById(id)
        if (commande == null) {
            return ResponseEntity.status(404).build()
        }
        return ResponseEntity.status(200).body(commande)
    }

    @PostMapping
    fun add(@RequestBody commande: Commande): ResponseEntity<Commande> {
        return ResponseEntity.status(201).body(service.add(commande))
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody commande: Commande): ResponseEntity<Commande> {
        if (service.getById(id) == null) {
            return ResponseEntity.status(404).build()
        }
        return ResponseEntity.status(200).body(service.update(id, commande))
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
