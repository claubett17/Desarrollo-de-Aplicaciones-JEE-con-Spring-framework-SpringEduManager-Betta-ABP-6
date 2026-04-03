package com.untec.SpringEduManager.repository;

import com.untec.SpringEduManager.model.Relator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RelatorRepository extends JpaRepository<Relator, Long> {
}