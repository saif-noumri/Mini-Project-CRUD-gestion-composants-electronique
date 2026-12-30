package ma.ofppt.gestion_composants_electronique.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*

@Entity
@Table(name = "produits")
data class Produit(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(name = "nom_produit", nullable = false)
    var nomProduit: String = "",

    var prix: Double = 0.0,
    var stock: Int = 0,

    @JsonIgnore
    @ManyToMany(mappedBy = "produits")
    var paniers: MutableList<Panier> = mutableListOf()
)