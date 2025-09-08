package com.schwedlermobile.MagicFridgeAI.repository;

import com.schwedlermobile.MagicFridgeAI.model.FoodEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodRepository extends JpaRepository<FoodEntity, Long> {
}
