package pk.kj.pasir_kantor_jolanta.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pk.kj.pasir_kantor_jolanta.model.Membership;

import java.util.List;

@Repository
public interface MembershipRepository  extends JpaRepository<Membership, Long> {
    List<Membership> findByGroupId(Long group);
    boolean existsByGroupIdAndUserId(Long groupId, Long userId);
    void deleteByGroupId(Long groupId);
}