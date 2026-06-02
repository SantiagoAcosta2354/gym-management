package com.gym.gymmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gym.gymmanagement.entity.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
}
