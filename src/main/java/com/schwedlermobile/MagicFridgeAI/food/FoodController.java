package com.schwedlermobile.MagicFridgeAI.food;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodController {

    private final FoodService service;
    private final FoodMapper foodMapper;

    public FoodController(FoodService service, FoodMapper foodMapper) {
        this.service = service;
        this.foodMapper = foodMapper;
    }

    //CREATRE
    @PostMapping(name = "/create")
    public ResponseEntity<?> createFood(@RequestBody FoodDTO foodDTO){
      FoodDTO food = service.createFood(foodDTO);
      return ResponseEntity.status(HttpStatus.CREATED).body("Comida cadastrada com sucesso" + food.getName());
    }

    //READ
    @GetMapping("/showFoodById{id}")
    public ResponseEntity<?> showFoodById(@PathVariable Long id){
        FoodDTO food = service.showFoodById(id);
        if (food != null){
            return ResponseEntity.ok(food);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("A comida com o ID: " + food.getId() + " nao foi encontrada no banco de dados");
    }

    //READ
    @GetMapping("/showAllFoods")
    public ResponseEntity<List<?>> showAllFoods(){
        List<FoodDTO> foods = service.showAllFoods();
        return ResponseEntity.ok(foods);
    }

    //UPDATE
    @PutMapping("/updateFood{id}")
    public  ResponseEntity<?> updateFood(@PathVariable Long id, @RequestBody FoodDTO foodDTO){
     FoodDTO food = service.updateFood(id, foodDTO);
     if (food != null){
         return ResponseEntity.ok(food);
     }else {
         return ResponseEntity.status(HttpStatus.NOT_FOUND).body("A comida com o ID: " + food.getId() + " nao foi encontrada no banco de dados");
     }
    }

    //DELETE
    @DeleteMapping("/deleteFood{id}")
    public ResponseEntity<?> deleteFood(@PathVariable Long id){
       if (service.showFoodById(id) != null){
           service.deleteFood(id);
           return ResponseEntity.ok("Comida com o ID:" + id + " foi deletada com sucesso");
       }else {
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body("A comida com o ID:" + id + " nao foi encontrada no banco de dados");
       }
    }
}
