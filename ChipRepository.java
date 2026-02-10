package com.projetojpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.projetojpa.entities.Chip;
		
public interface ChipRepository extends JpaRepository <Chip, Long>{

}
