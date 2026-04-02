package com.appointments.patient_appointment.repo;

import com.appointments.patient_appointment.model.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

public interface UserAccountRepository extends JpaRepository<UserAccount, UUID> {
    //find users by username
    Optional<UserAccount> findByUsername(String username);
}
