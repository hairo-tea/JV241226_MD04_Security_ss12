package ra.session12.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ra.session12.config.AccountPrincipal;
import ra.session12.dto.request.OrderRequestDTO;
import ra.session12.dto.response.DataResponse;
import ra.session12.entity.Order;
import ra.session12.service.OrderService;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping
    public ResponseEntity<DataResponse<Page<Order>>> findAll(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size
    ){
        return orderService.findAll(PageRequest.of(page, size));
    }

    @PostMapping("/create")
    public ResponseEntity<DataResponse<?>> createOrder(@RequestBody OrderRequestDTO requestDTO,
                                                       @AuthenticationPrincipal AccountPrincipal accountPrincipal){
        return orderService.createOrder(requestDTO,accountPrincipal.getAccount());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DataResponse<?>> getOrderById(@PathVariable long id){
        return orderService.findOrderById(id);
    }
}
