package com.example.krishna_api.repo;

import com.example.krishna_api.model.CustomerDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepo extends JpaRepository<CustomerDetail,Long> {
}
