package com.appointments.patient_appointment.service;

import com.appointments.patient_appointment.exception.DuplicateResourceException;
import com.appointments.patient_appointment.exception.ResourceNotFoundException;
import com.appointments.patient_appointment.model.Appointment;
import com.appointments.patient_appointment.model.AppointmentStatus;
import com.appointments.patient_appointment.model.Patient;
import com.appointments.patient_appointment.model.Slot;
import com.appointments.patient_appointment.repo.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final SlotService slotService;
    private final PatientService patientService;

    @Transactional
    public Appointment bookAppointment(UUID patientId, UUID slotId, String notes){
        Patient patient = patientService.getPatientById(patientId);
        Slot slot = slotService.getSlotById(slotId);

        if(slot.isBooked()){
            throw new DuplicateResourceException("Slot with id: " + slotId + " already booked");
        }

        slotService.updateBooking(slot.getId(), true);

        Appointment appointment = Appointment
                .builder()
                .slot(slot)
                .patient(patient)
                .notes(notes)
                .status(AppointmentStatus.SCHEDULED)
                .build();

        appointmentRepository.save(appointment);
        return appointment;
    }


        @Transactional
    public Appointment cancelAppointment(UUID id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + id));

        Slot slot = appointment.getSlot();
        //updating slot booking to false
        slotService.updateBooking(slot.getId(), false);

        //setting appointment status to cancelled
        appointment.setStatus(AppointmentStatus.CANCELLED);
        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAppointmentsByPatient(UUID patientId){
        return appointmentRepository.findByPatientId(patientId);
    }

    @Transactional
    public Appointment completeAppointment(UUID id){
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + id));

        appointment.setStatus(AppointmentStatus.COMPLETED);

        return appointmentRepository.save(appointment);
    }

}
