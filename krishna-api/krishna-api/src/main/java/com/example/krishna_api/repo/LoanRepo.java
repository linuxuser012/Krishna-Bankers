package com.example.krishna_api.repo;

import com.example.krishna_api.model.LoanDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepo extends JpaRepository<LoanDetail,Long> {
}
