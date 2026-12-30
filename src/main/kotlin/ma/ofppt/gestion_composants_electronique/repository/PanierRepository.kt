package ma.ofppt.gestion_composants_electronique.repository

import ma.ofppt.gestion_composants_electronique.entity.Panier
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PanierRepository : JpaRepository<Panier, Long>
