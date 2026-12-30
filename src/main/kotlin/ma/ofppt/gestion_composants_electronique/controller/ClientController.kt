package ma.ofppt.gestion_composants_electronique.controller

import ma.ofppt.gestion_composants_electronique.entity.Client
import ma.ofppt.gestion_composants_electronique.service.ClientService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/clients")
class ClientController(private val service: ClientService) {

    @GetMapping
    fun getAll() = service.getAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Client> {
        val client = service.getById(id)
        if (client == null) {
            return ResponseEntity.status(404).build()
        }
        return ResponseEntity.status(200).body(client)
    }

    @PostMapping
    fun add(@RequestBody client: Client): ResponseEntity<Client> {
        return ResponseEntity.status(201).body(service.add(client))
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody client: Client): ResponseEntity<Client> {
        if (service.getById(id) == null) {
            return ResponseEntity.status(404).build()
        }
        return ResponseEntity.status(200).body(service.update(id, client))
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