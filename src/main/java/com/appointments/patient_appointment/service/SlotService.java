package com.appointments.patient_appointment.service;

import com.appointments.patient_appointment.exception.ResourceNotFoundException;
import com.appointments.patient_appointment.model.Slot;
import com.appointments.patient_appointment.repo.SlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SlotService {
    private final SlotRepository slotRepository;

    @Transactional
    public Slot createSlot(Slot slot){
        return slotRepository.save(slot);
    }

    public List<Slot> getAvailableSlotsByDoctor(UUID doctorId){
        return slotRepository.findByDoctorIdAndIsBookedFalse(doctorId);
    }

    public Slot getSlotById(UUID id){
        return slotRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Slot not found with id: " + id));
    }

    @Transactional
    public Slot updateBooking(UUID id, boolean booked) {
        Slot slot = getSlotById(id);
        slot.setBooked(booked);

        return slotRepository.save(slot);
    }
}
