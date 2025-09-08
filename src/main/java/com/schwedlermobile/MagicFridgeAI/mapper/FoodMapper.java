package com.schwedlermobile.MagicFridgeAI.mapper;

import com.schwedlermobile.MagicFridgeAI.dto.FoodDTO;
import com.schwedlermobile.MagicFridgeAI.model.FoodEntity;
import org.springframework.stereotype.Component;

@Component
public class FoodMapper {

    public FoodEntity map(FoodDTO foodDTO) {
        FoodEntity foodEntity = new FoodEntity();
        foodEntity.setId(foodDTO.getId());
        foodEntity.setName(foodDTO.getName());
        foodEntity.setCategory(foodDTO.getCategory());
        foodEntity.setQuantity(foodDTO.getQuantity());
        foodEntity.setValidate(foodDTO.getValidate());
        return foodEntity;
    }

    public FoodDTO map(FoodEntity foodEntity) {
        FoodDTO foodDTO = new FoodDTO();
        foodDTO.setId(foodEntity.getId());
        foodDTO.setName(foodEntity.getName());
        foodDTO.setCategory(foodEntity.getCategory());
        foodDTO.setQuantity(foodEntity.getQuantity());
        foodDTO.setValidate(foodEntity.getValidate());
        return foodDTO;
    }
}
