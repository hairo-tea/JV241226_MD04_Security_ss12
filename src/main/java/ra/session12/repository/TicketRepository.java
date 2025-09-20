package ra.session12.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session12.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}
