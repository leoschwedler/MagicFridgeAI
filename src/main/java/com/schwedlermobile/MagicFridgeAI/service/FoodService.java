package com.schwedlermobile.MagicFridgeAI.service;

import com.schwedlermobile.MagicFridgeAI.dto.FoodDTO;
import com.schwedlermobile.MagicFridgeAI.model.FoodEntity;
import com.schwedlermobile.MagicFridgeAI.mapper.FoodMapper;
import com.schwedlermobile.MagicFridgeAI.repository.FoodRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FoodService {

    private final FoodRepository repository;
    private final FoodMapper foodMapper;

    public FoodService(FoodRepository foodRepository, FoodMapper foodMapper) {
        this.repository = foodRepository;
        this.foodMapper = foodMapper;
    }

    //CREATRE
    public FoodDTO createFood(FoodDTO foodDTO){
        FoodEntity foodEntity = foodMapper.map(foodDTO);
        foodEntity = repository.save(foodEntity);
        return foodMapper.map(foodEntity);
    }

    //READ
    public FoodDTO showFoodById(Long id){
        Optional<FoodEntity> food = repository.findById(id);
        return food.map(foodMapper::map).orElse(null);
    }

    //READ
    public List<FoodDTO> showAllFoods(){
        List<FoodEntity> foods = repository.findAll();
        return foods.stream()
                .map(foodMapper::map)
                .collect(Collectors.toList());
    }

    //UPDATE
    public  FoodDTO updateFood(Long id, FoodDTO foodDTO){
        Optional<FoodEntity> food = repository.findById(id);
        if (food.isPresent()){
            FoodEntity foodExist = foodMapper.map(foodDTO);
            foodExist.setId(id);
            FoodEntity foodSaved = repository.save(foodExist);
            return foodMapper.map(foodSaved);
        }
        return null;
    }

    //DELETE
    public void deleteFood(Long id){
        repository.deleteById(id);
    }
}
