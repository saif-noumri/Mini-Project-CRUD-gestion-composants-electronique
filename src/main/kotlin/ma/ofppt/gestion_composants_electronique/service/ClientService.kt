package ma.ofppt.gestion_composants_electronique.service

import ma.ofppt.gestion_composants_electronique.entity.Client
import ma.ofppt.gestion_composants_electronique.repository.ClientRepository
import org.springframework.stereotype.Service

@Service
class ClientService(private val repository: ClientRepository) {

    fun add(client: Client) = repository.save(client)

    fun getAll() = repository.findAll()

    fun getById(id: Long) = repository.findById(id).orElse(null)

    fun update(id: Long, client: Client) = repository.save(client.copy(id = id))

    fun delete(id: Long) = repository.deleteById(id)
}
