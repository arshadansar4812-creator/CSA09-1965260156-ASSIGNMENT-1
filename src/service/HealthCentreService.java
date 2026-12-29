package service;

import model.Models.*;
import java.util.*;

public final class HealthCentreService {
    private final String branchId;
    private long nextToken = 1;
    private int registeredCount = 0;
    private final List<Doctor> doctors = new ArrayList<>();
    private final List<Patient> patients = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();
    private long arrivalSequence = 0;
    private final PriorityQueue<QueueEntry> waiting = new PriorityQueue<>(
        Comparator.<QueueEntry>comparingInt(e -> e.patient.calculatePriority()).reversed()
                  .thenComparingLong(e -> e.arrival));

    private static final class QueueEntry {
        private final Patient patient;
        private final long arrival;
        private QueueEntry(Patient patient, long arrival) { this.patient = patient; this.arrival = arrival; }
    }

    public HealthCentreService(String branchId) {
        if (branchId == null || branchId.isBlank()) throw new IllegalArgumentException("Branch ID required");
        this.branchId = branchId;
    }

    public void addDoctor(Doctor doctor) { doctors.add(Objects.requireNonNull(doctor)); }
    public void register(Patient patient) {
        Objects.requireNonNull(patient);
        if (patients.contains(patient)) throw new IllegalArgumentException("Duplicate patient ID");
        if (nextToken == Long.MAX_VALUE) throw new IllegalStateException("Token sequence exhausted");
        patient.assignToken(nextToken++);
        patients.add(patient);
        registeredCount++;
    }
    public Appointment book(Patient patient, Doctor doctor, java.time.LocalDate date,
                            java.time.LocalTime time, boolean tele) {
        Objects.requireNonNull(patient); Objects.requireNonNull(doctor);
        Objects.requireNonNull(date); Objects.requireNonNull(time);
        if (!patients.contains(patient)) throw new IllegalArgumentException("Register patient before booking");
        for (Appointment old : appointments) {
            boolean sameSlot = old.getDoctor().getDoctorId().equals(doctor.getDoctorId())
                    && old.getDate().equals(date) && old.getTime().equals(time);
            if (sameSlot) return null;
        }
        Appointment appointment = new Appointment(patient, doctor, date, time, tele, patient.getToken());
        appointments.add(appointment);
        return appointment;
    }
    public void enqueue(Patient patient) {
        if (!patients.contains(Objects.requireNonNull(patient)))
            throw new IllegalArgumentException("Register patient before queueing");
        waiting.offer(new QueueEntry(patient, arrivalSequence++));
    }
    public Patient callNext() {
        QueueEntry next = waiting.poll();
        return next == null ? null : next.patient;
    }
    public Bill generateBill(Patient patient, Doctor doctor, boolean tele, boolean subsidy) {
        if (!patients.contains(patient)) throw new IllegalArgumentException("Unknown patient");
        return new Bill(patient, doctor, tele, subsidy);
    }
    public String dailySummary() {
        return "branch=" + branchId + ", registered=" + registeredCount
                + ", appointments=" + appointments.size() + ", waiting=" + waiting.size();
    }
}
