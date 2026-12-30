package ma.ofppt.gestion_composants_electronique.entity

import jakarta.persistence.*

@Entity
@Table(name = "paniers")
data class Panier(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne
    @JoinColumn(name = "id_client", nullable = false)
    var client: Client? = null,

    @ManyToMany
    @JoinTable(
        name = "panier_produits",
        joinColumns = [JoinColumn(name = "panier_id")],
        inverseJoinColumns = [JoinColumn(name = "produit_id")]
    )
    var produits: MutableList<Produit> = mutableListOf()
)