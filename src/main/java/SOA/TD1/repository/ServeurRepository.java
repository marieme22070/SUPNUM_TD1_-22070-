// package SOA.TD1.repository;

// import SOA.TD1.model.Serveur;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;

// import java.util.Optional;

// @Repository
// public interface ServeurRepository extends JpaRepository<Serveur, Long> {
//     Optional<Serveur> findByNom(String nom);
//     boolean existsByNom(String nom);
// }

package SOA.TD1.repository;

import SOA.TD1.model.Serveur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServeurRepository extends JpaRepository<Serveur, Long> {

    boolean existsByNom(String nom);
}
