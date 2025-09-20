package ra.session12.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketRequestSTO {
    @NotBlank
    private String ticketName ;
    @NotBlank
    private String description ;
    @NotNull
    @Min(0)
    private double price ;
}
