package app;

import model.Models.*;
import service.HealthCentreService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        HealthCentreService centre = new HealthCentreService("MAIN");
        Doctor doctor = new Doctor("D01", "Dr. Kumar", "General Medicine", new BigDecimal("300.00"));
        centre.addDoctor(doctor);

        Patient walkIn = new WalkInPatient("P101", "Arun", 67, false);
        Patient emergency = new EmergencyPatient("P102", "Meena", 34, "Urgent assessment");
        Patient appointmentPatient = new AppointmentPatient(
                "P103", "Ravi", 42, LocalDate.now(), LocalTime.of(10, 30), true);

        centre.register(walkIn);
        centre.register(emergency);
        centre.register(appointmentPatient);
        System.out.println("Registered " + walkIn.getName() + " with token " + walkIn.getToken());
        System.out.println("Registered " + emergency.getName() + " with token " + emergency.getToken());
        System.out.println("Registered " + appointmentPatient.getName() + " with token " + appointmentPatient.getToken());

        Appointment a1 = centre.book(appointmentPatient, doctor, LocalDate.now(), LocalTime.of(10, 30), true);
        Appointment a2 = centre.book(walkIn, doctor, LocalDate.now(), LocalTime.of(11, 0), false);
        Appointment conflict = centre.book(emergency, doctor, LocalDate.now(), LocalTime.of(10, 30), false);
        if (a1 != null) System.out.println("Booked: " + a1);
        if (a2 != null) System.out.println("Booked: " + a2);
        if (conflict == null) System.out.println("Rejected: doctor slot already booked");

        centre.enqueue(walkIn);
        centre.enqueue(emergency);
        centre.enqueue(appointmentPatient);
        Patient next;
        while ((next = centre.callNext()) != null) {
            System.out.println("Next patient: " + next.getName() + " | priority=" + next.calculatePriority());
        }

        Bill bill = centre.generateBill(appointmentPatient, doctor, true, true);
        System.out.println(bill);
        System.out.println("Daily summary: " + centre.dailySummary());
    }
}
