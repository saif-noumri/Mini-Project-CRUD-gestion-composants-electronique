
package ma.ofppt.gestion_composants_electronique.entity

import jakarta.persistence.*

@Entity
@Table(name = "commandes")
data class Commande(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    var date: String = "",
    var total: Double = 0.0,
    var status: String = "EN_ATTENTE",

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    var client: Client? = null
)
