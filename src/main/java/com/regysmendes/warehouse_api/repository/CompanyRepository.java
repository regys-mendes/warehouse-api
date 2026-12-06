package com.regysmendes.warehouse_api.repository;

import com.regysmendes.warehouse_api.entities.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}
