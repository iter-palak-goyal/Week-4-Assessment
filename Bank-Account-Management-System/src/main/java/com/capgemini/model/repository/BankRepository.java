package com.capgemini.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.capgemini.model.entity.BankEntity;

@Repository
public interface BankRepository extends JpaRepository<BankEntity, Integer> {

}