package ma.ofppt.gestion_composants_electronique.service

import ma.ofppt.gestion_composants_electronique.entity.Panier
import ma.ofppt.gestion_composants_electronique.repository.PanierRepository
import org.springframework.stereotype.Service

@Service
class PanierService(private val repository: PanierRepository) {

    fun add(panier: Panier) = repository.save(panier)

    fun getAll() = repository.findAll()

    fun getById(id: Long) = repository.findById(id).orElse(null)

    fun update(id: Long, panier: Panier) = repository.save(panier.copy(id = id))

    fun delete(id: Long) = repository.deleteById(id)
}