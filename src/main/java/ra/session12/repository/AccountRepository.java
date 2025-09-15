package ra.session12.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session12.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Account findByUsername(String username);
}
