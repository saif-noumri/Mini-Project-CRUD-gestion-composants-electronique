
package ma.ofppt.gestion_composants_electronique.repository

import ma.ofppt.gestion_composants_electronique.entity.Commande
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CommandeRepository : JpaRepository<Commande, Long>
