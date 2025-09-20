package ra.session12.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class OrderRequestDTO {
    private Map<Long,Integer> foodIds ;
    private Map<Long,Integer> ticketIds ;
}
