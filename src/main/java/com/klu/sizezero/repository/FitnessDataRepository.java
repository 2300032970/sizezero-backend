package com.klu.sizezero.repository;

import com.klu.sizezero.model.FitnessData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FitnessDataRepository extends JpaRepository<FitnessData, Long> {
}