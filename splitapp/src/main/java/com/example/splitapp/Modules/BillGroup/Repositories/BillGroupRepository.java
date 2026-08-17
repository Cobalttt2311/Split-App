package com.example.splitapp.Modules.BillGroup.Repositories;

import com.example.splitapp.Modules.BillGroup.Model.BillGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillGroupRepository extends JpaRepository<BillGroup, Long> {
}
