package ra.session12.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class OrderFoodDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
    @ManyToOne
    @JoinColumn(name = "food_id")
    private Food food;
    private int quantity;
    private double priceBuy;
    //id (Long) : mã chi tiết đồ ăn đã mua .
    //order (Order) : đơn hàng liên kết .
    //food (Food) : món ăn liên kết .
    //quantity (Integer) : số lượng món ăn .
    //priceBuy (Double) : giá tại thời điểm mua .
}
