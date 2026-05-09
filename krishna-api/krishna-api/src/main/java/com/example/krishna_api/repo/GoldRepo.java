package com.example.krishna_api.repo;

import com.example.krishna_api.model.GoldDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GoldRepo extends JpaRepository<GoldDetail,Long> {
}
