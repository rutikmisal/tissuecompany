package com.tissue.tissuecompany.repository;

import com.tissue.tissuecompany.entity.TissueOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<TissueOrder, Long> {
    List<TissueOrder> findByCustomer_TokenNumber(String tokenNumber);
}