package ra.session12.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session12.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
