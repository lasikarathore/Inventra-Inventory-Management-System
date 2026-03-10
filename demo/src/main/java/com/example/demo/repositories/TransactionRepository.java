package com.example.demo.repositories;

import com.example.demo.models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.Repository;

public interface TransactionRepository extends JpaRepository<Transaction, Long>, JpaSpecificationExecutor<Transaction> {


  //jpa repository ( norml wali) --> crudoperations extend
  //jpa specification executor --> dynamic query run ke liye ( 50 rs in account jese he 100 rs hoe extecute hoe query)
  }

