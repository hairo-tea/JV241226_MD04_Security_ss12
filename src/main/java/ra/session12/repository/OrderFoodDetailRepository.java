package ra.session12.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session12.entity.OrderFoodDetail;

import java.util.List;

public interface OrderFoodDetailRepository extends JpaRepository<OrderFoodDetail, Long> {
    List<OrderFoodDetail> findByOrderId(Long orderId);
}
