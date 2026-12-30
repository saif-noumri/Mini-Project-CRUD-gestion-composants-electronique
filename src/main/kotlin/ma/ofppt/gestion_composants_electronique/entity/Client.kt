package ma.ofppt.gestion_composants_electronique.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*

@Entity
@Table(name = "clients")
data class Client(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    var nom: String = "",

    @Column(nullable = false)
    var prenom: String = "",

    @Column(nullable = false)
    var email: String = "",

    var adress: String = "",
    var tel: String = ""
) {
    @JsonIgnore
    @OneToMany(mappedBy = "client")
    var commandes: MutableList<Commande> = mutableListOf()

    @JsonIgnore
    @OneToMany(mappedBy = "client")
    var paniers: MutableList<Panier> = mutableListOf()
}