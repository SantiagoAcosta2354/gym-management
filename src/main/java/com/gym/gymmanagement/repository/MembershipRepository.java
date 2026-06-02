package com.gym.gymmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gym.gymmanagement.entity.Membership;

public interface MembershipRepository extends JpaRepository<Membership, Long> {
}
