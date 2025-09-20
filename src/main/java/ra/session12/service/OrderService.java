package ra.session12.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ra.session12.dto.request.OrderRequestDTO;
import ra.session12.dto.response.DataResponse;
import ra.session12.dto.response.OrderResponse;
import ra.session12.entity.*;
import ra.session12.repository.OrderFoodDetailRepository;
import ra.session12.repository.OrderRepository;
import ra.session12.repository.OrderTicketDetailRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderFoodDetailRepository orderFoodDetailRepository;

    @Autowired
    private OrderTicketDetailRepository orderTicketDetailRepository;

    private final Logger logger = LoggerFactory.getLogger(OrderService.class);
    @Autowired
    private FoodServiceImpl foodServiceImpl;
    @Autowired
    private TicketServiceImpl ticketServiceImpl;

    //Lấy danh sách đơn hàng có phân trang nhưng không
    // bao gồm chi tiết của đơn hàng (không có OrderFoodDetail và OrderTicketDetail
    public ResponseEntity<DataResponse<Page <Order>>> findAll(Pageable pageable){
        DataResponse<Page<Order>> dataResponse = DataResponse
                .<Page<Order>>builder()
                .message("Get all orders successful")
                .data(orderRepository.findAll(pageable))
                .status(200)
                .build();
        return ResponseEntity.status(200).body(dataResponse);
    }
    //Tạo đơn hàng mới , khi thêm mới đơn hàng thì thêm luôn cả các đồ ăn đã đặt và
    // vé vào cửa của đơn hàng đó vào các bảng OrderFoodDetail và OrderTicketDetail tương ứng
    public ResponseEntity<DataResponse<?>> createOrder(OrderRequestDTO requestDTO, Account account){
        double totalPriceFood = 0;
        double totalPriceTicket = 0;
        //Tính tổng tiền đồ ăn
        for (Map.Entry<Long, Integer> entry : requestDTO.getFoodIds().entrySet()) {
            Food food = foodServiceImpl.findById(entry.getKey());
            totalPriceFood += food.getPrice() * entry.getValue();
        }
        //Tính tổng tiền vé
        for (Map.Entry<Long, Integer> entry : requestDTO.getTicketIds().entrySet()) {
            Ticket ticket = ticketServiceImpl.findById(entry.getKey());
            totalPriceTicket += ticket.getPrice() * entry.getValue();
        }
        Order order = new Order();
        order.setOrderDate(LocalDateTime.now());
        order.setSalesAgent(account);
        order.setTotalAmount(totalPriceFood + totalPriceTicket);
        try {
            Order newOrder = orderRepository.save(order);
            for (Map.Entry<Long, Integer> entry : requestDTO.getFoodIds().entrySet()) {
                Food food = foodServiceImpl.findById(entry.getKey());
                OrderFoodDetail orderFoodDetail = new OrderFoodDetail();
                orderFoodDetail.setOrder(newOrder);
                orderFoodDetail.setFood(food);
                orderFoodDetail.setQuantity(entry.getValue());
                orderFoodDetail.setPriceBuy(food.getPrice());
                orderFoodDetailRepository.save(orderFoodDetail);
            }

            for (Map.Entry<Long, Integer> entry : requestDTO.getTicketIds().entrySet()) {
                Ticket ticket = ticketServiceImpl.findById(entry.getKey());
                OrderTicketDetail orderTicketDetail = new OrderTicketDetail();
                orderTicketDetail.setOrder(newOrder);
                orderTicketDetail.setTicket(ticket);
                orderTicketDetail.setQuantity(entry.getValue());
                orderTicketDetail.setPriceBuy(ticket.getPrice());
                orderTicketDetailRepository.save(orderTicketDetail);
            }
            DataResponse<Order> dataResponse = DataResponse
                    .<Order>builder()
                    .message("Create order successful")
                    .data(newOrder)
                    .status(201)
                    .build();
            return ResponseEntity.status(201).body(dataResponse);
        } catch (Exception e) {
            logger.error(e.getMessage());
            DataResponse<?> dataResponse = DataResponse
                    .builder()
                    .message("Create order failed: " + e.getMessage())
                    .status(400)
                    .build();
            return ResponseEntity.status(400).body(dataResponse);
        }
    }
    //Lấy thông tin đơn hàng theo id , khi lấy về đơn hàng thì lấy luôn cả các đồ ăn
    // và vé vào cửa của đơn hàng đó ( chi tiết của đơn hàng)
    public Order findById(Long id){
        return orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
    }
    public ResponseEntity<DataResponse<?>> findOrderById(Long orderId){
        Order order = findById(orderId);
        if (order != null){
            OrderResponse orderResponse = new OrderResponse();
            orderResponse.setId(order.getId());
            orderResponse.setSalesAgent(order.getSalesAgent().getFullName());
            orderResponse.setTotalAmount(order.getTotalAmount());
            orderResponse.setOrderDate(order.getOrderDate());
            List<OrderFoodDetail> orderFoodDetails = orderFoodDetailRepository.findByOrderId(orderId);
            List<OrderTicketDetail> orderTicketDetails = orderTicketDetailRepository.findByOrderId(orderId);
            Map<String, Integer> foods = orderFoodDetails.stream().collect(
                    Collectors.toMap(ofd -> ofd.getFood().getFoodName(), OrderFoodDetail::getQuantity));
            Map<String, Integer> tickets = orderTicketDetails.stream().collect(
                    Collectors.toMap(otd -> otd.getTicket().getTicketName(), OrderTicketDetail::getQuantity));
            orderResponse.setFoods(foods);
            orderResponse.setTickets(tickets);
            DataResponse<DataResponse<OrderResponse>> dataResponse = DataResponse
                    .<DataResponse<OrderResponse>>builder()
                    .message("Get order by id successful")
                    .data(DataResponse.<OrderResponse>builder()
                            .data(orderResponse)
                            .message("Success")
                            .status(200)
                            .build())
                    .status(200)
                    .build();
            return ResponseEntity.status(200).body(dataResponse);
        }else {
            DataResponse<DataResponse<OrderResponse>> dataResponse = DataResponse
                    .<DataResponse<OrderResponse>>builder()
                    .message("Order not found with id: " + orderId)
                    .status(404)
                    .build();
            return ResponseEntity.status(404).body(dataResponse);
        }
    }


}
