package ra.session12.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.session12.dto.request.TicketRequestSTO;
import ra.session12.dto.response.DataResponse;
import ra.session12.entity.Ticket;
import ra.session12.service.TicketServiceImpl;

@RestController
@RequestMapping("/api/v1/tickets")
public class TicketController {
    @Autowired
    private TicketServiceImpl ticketService;

    //GET /api/v1/tickets: Lấy danh sách vé có phân trang.
    @GetMapping
    public ResponseEntity<DataResponse<Page<Ticket>>> findAll(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size
    ) {
        return ticketService.findAll(PageRequest.of(page, size));
    }

    //POST /api/v1/tickets/add: Thêm mới vé. Nếu thêm mới có lỗi thì ghi log lỗi đó vào file app.log.
    @PostMapping("/add")
    public ResponseEntity<DataResponse<?>> add(@Valid @RequestBody TicketRequestSTO ticketDTO) {
        return ticketService.createTicket(ticketDTO);
    }
    //PUT /api/v1/tickets/edit/{id}: Cập nhật vé theo ID .
    // Nếu cập nhật bị lỗi thì ghi log vào file app.log .
    @PutMapping("/edit/{id}")
    public ResponseEntity<DataResponse<?>> updateTicket(@Valid @RequestBody TicketRequestSTO ticketDTO, @PathVariable long id){
        return ticketService.updateTicket(ticketDTO,id);
    }

    //DELETE /api/v1/tickets/delete/{id}: Xóa vé theo ID. Nếu xóa bị lỗi thì ghi log vào file app.log .
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<DataResponse<?>> deleteTicket(@PathVariable long id) {
        return ticketService.deleteTicket(id);
    }
}
