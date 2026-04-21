package com.fsb.onlinestoreapi.dao.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fsb.onlinestoreapi.dao.entities.Product;
@Repository
public interface ProductRepository extends JpaRepository<Product,Long>{

}
