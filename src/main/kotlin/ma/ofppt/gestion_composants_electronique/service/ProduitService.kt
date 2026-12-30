package ma.ofppt.gestion_composants_electronique.service

import ma.ofppt.gestion_composants_electronique.entity.Produit
import ma.ofppt.gestion_composants_electronique.repository.ProduitRepository
import org.springframework.stereotype.Service

@Service
class ProduitService(private val repository: ProduitRepository) {

    fun getAll() = repository.findAll()

    fun getById(id: Long) = repository.findById(id).orElse(null)

    fun add(produit: Produit) = repository.save(produit)

    fun update(id: Long, produit: Produit) = repository.save(produit.copy(id = id))

    fun delete(id: Long) = repository.deleteById(id)
}