package com.schwedlermobile.MagicFridgeAI.food;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FoodDTO {

    private Long id;

    private String name;

    private Category category;

    private Integer quantity;

    private LocalDate validate;
}
