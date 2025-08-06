package com.example.toursandtravels.namotravels.Repo;

import com.example.toursandtravels.namotravels.Entity.PackageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PackageRepository extends JpaRepository<PackageEntity, Long> {
    
}
