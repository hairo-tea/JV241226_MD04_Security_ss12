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
public class OrderTicketDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "order_id")
    private  Order order;
    @ManyToOne
    @JoinColumn(name = "ticket_id")
    private Ticket ticket;
    private int quantity;
    private double priceBuy;
    //id (Long)  : mã chi tiết vé đã mua .
    //order (Order) : đơn hàng liên kết
    //ticket (Ticket) : loại vé đã liên kết
    //quantity (Integer) : số lượng vé .
    //priceBuy (Double) : giá tại thời điểm mua .
}
