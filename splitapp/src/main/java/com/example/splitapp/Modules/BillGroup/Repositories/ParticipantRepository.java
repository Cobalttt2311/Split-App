package com.example.splitapp.Modules.BillGroup.Repositories;

import com.example.splitapp.Modules.BillGroup.Model.Participant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParticipantRepository extends JpaRepository<Participant, Long> {
}
