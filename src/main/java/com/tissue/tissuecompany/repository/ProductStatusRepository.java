package com.tissue.tissuecompany.repository;

import com.tissue.tissuecompany.entity.ProductStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductStatusRepository extends JpaRepository<ProductStatus, Long> {
}
