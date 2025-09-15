package ra.session12.mapper;

import lombok.Builder;
import lombok.Data;
import org.springframework.stereotype.Component;
import ra.session12.dto.request.FoodRequestDTO;
import ra.session12.entity.Food;

@Component
@Data
@Builder
public class FoodMapper {
    public Food mapToEntity(FoodRequestDTO foodRequestDTO) {
        Food food = new Food();
        food.setFoodName(foodRequestDTO.getFoodName());
        food.setPrice(foodRequestDTO.getPrice());
        food.setDescription(foodRequestDTO.getDescription());
        return food;
    }
}
