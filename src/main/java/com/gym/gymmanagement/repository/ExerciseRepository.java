package com.gym.gymmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gym.gymmanagement.entity.Exercise;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {
}
