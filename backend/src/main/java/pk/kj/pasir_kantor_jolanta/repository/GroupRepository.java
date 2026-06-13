package pk.kj.pasir_kantor_jolanta.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pk.kj.pasir_kantor_jolanta.model.Group;
import pk.kj.pasir_kantor_jolanta.model.User;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {
    List<Group> findByMemberships_User(User user);
}
