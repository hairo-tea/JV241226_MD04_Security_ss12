package ra.session12.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ra.session12.dto.request.FoodRequestDTO;
import ra.session12.dto.response.DataResponse;
import ra.session12.entity.Food;
import ra.session12.mapper.FoodMapper;
import ra.session12.repository.FoodRepository;

import java.util.List;
import java.util.NoSuchElementException;


@Service
public class FoodServiceImpl {
    @Autowired
    private FoodRepository foodRepository;
    private final Logger logger = LoggerFactory.getLogger(FoodServiceImpl.class);

    @Autowired
    private FoodMapper foodMapper;

    // Lấy danh sách món ăn có phân trang.

    public ResponseEntity<DataResponse<Page<Food>>> findAll(Pageable pageable) {
        DataResponse<Page<Food>> dataResponse = DataResponse
                .<Page<Food>>builder()
                .message("Get all foods successful")
                .data(foodRepository.findAll(pageable))
                .status(200)
                .build();
        return ResponseEntity.status(200).body(dataResponse);
    }

    public List<Food> findAll() {
        return foodRepository.findAll();
    }

    //POST/api/v1/foods/add: Thêm mới món ăn. Khi có lỗi không
    // thêm mới được vào cơ sở dữ liệu thì ghi log lỗi đó vào file app.log
    public ResponseEntity<DataResponse<?>> addFood(FoodRequestDTO foodRequestDTO) {
        Food food = foodMapper.mapToEntity(foodRequestDTO);
        try {
            Food newFood = foodRepository.save(food);
            DataResponse<Food> dataResponse = DataResponse
                    .<Food>builder()
                    .message("Add food successful")
                    .data(newFood)
                    .status(201)
                    .build();
            return ResponseEntity.status(201).body(dataResponse);
        } catch (Exception e) {
            logger.error(e.getMessage());
            DataResponse<?> dataResponse = DataResponse
                    .builder()
                    .message("Add food failed: " + e.getMessage())
                    .status(400)
                    .build();
            return ResponseEntity.status(400).body(dataResponse);
        }
    }

    // Cập nhật món ăn theo ID. Nếu cập nhật bị
    // lỗi thì ghi log vào file app.log .
    public Food findById(long id){
        return foodRepository.findById(id).orElseThrow(()-> new NoSuchElementException("Food not found with id: " + id));
    }

    public ResponseEntity<DataResponse<?>> updateFood(FoodRequestDTO requestDTO , long id){
        Food oldFood = findById(id);
        if (oldFood == null) {
            DataResponse<?> dataResponse = DataResponse
                    .builder()
                    .message("Food not found with id: " + id)
                    .status(404)
                    .build();
            return ResponseEntity.status(404).body(dataResponse);
        } else {
            oldFood.setFoodName(requestDTO.getFoodName());
            oldFood.setPrice(requestDTO.getPrice());
            oldFood.setDescription(requestDTO.getDescription());
            try {
                Food updatedFood = foodRepository.save(oldFood);
                DataResponse<Food> dataResponse = DataResponse
                        .<Food>builder()
                        .message("Update food successful")
                        .data(updatedFood)
                        .status(200)
                        .build();
                return ResponseEntity.status(200).body(dataResponse);
            } catch (Exception e) {
                logger.error(e.getMessage());
                DataResponse<?> dataResponse = DataResponse
                        .builder()
                        .message("Update food failed: " + e.getMessage())
                        .status(400)
                        .build();
                return ResponseEntity.status(400).body(dataResponse);
            }
        }
    }

    // Xóa món ăn theo ID.
    // Nếu xóa có lỗi thì ghi log lỗi đó vào file app.log .
    public ResponseEntity<DataResponse<String>> deleteFood(long id){
        Food oldFood = findById(id);
        if (oldFood == null) {
            DataResponse<String> dataResponse = DataResponse
                    .<String>builder()
                    .message("Food not found with id: " + id)
                    .status(404)
                    .build();
            return ResponseEntity.status(404).body(dataResponse);
        } else {
            try {
                foodRepository.delete(oldFood);
                DataResponse<String> dataResponse = DataResponse
                        .<String>builder()
                        .message("Delete food successful")
                        .data("Deleted food with id: " + id)
                        .status(200)
                        .build();
                return ResponseEntity.status(200).body(dataResponse);
            } catch (Exception e) {
                logger.error(e.getMessage());
                DataResponse<String> dataResponse = DataResponse
                        .<String>builder()
                        .message("Delete food failed: " + e.getMessage())
                        .status(400)
                        .build();
                return ResponseEntity.status(400).body(dataResponse);
            }
        }
    }
}
