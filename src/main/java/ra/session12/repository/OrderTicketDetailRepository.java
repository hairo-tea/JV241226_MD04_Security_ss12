package ra.session12.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session12.entity.OrderTicketDetail;

import java.util.List;

public interface OrderTicketDetailRepository extends JpaRepository<OrderTicketDetail, Long> {
    List<OrderTicketDetail> findByOrderId(Long orderId);
}
