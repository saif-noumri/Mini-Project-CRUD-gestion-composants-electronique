package ma.ofppt.gestion_composants_electronique.service

import ma.ofppt.gestion_composants_electronique.entity.Commande
import ma.ofppt.gestion_composants_electronique.repository.CommandeRepository
import org.springframework.stereotype.Service

@Service
class CommandeService(private val repository: CommandeRepository) {

    fun add(commande: Commande) = repository.save(commande)

    fun getAll() = repository.findAll()

    fun getById(id: Long) = repository.findById(id).orElse(null)

    fun update(id: Long, commande: Commande) = repository.save(commande.copy(id = id))

    fun delete(id: Long) = repository.deleteById(id)
}