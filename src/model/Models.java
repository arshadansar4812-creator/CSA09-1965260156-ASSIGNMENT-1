package model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

public final class Models {
    private Models() {}

    public interface Notifiable {
        void notifyPatient(String message);
        default String notificationChannel() { return "SMS / display"; }
    }

    public interface Payable {
        BigDecimal calculateAmount();
        static boolean isValidAmount(BigDecimal amount) {
            return amount != null && amount.signum() >= 0;
        }
    }

    public enum PaymentStatus { UNPAID, PAID, REFUNDED }

    public abstract static class Patient implements Notifiable {
        private final String patientId;
        private String name;
        private int age;
        private final boolean subsidyEligible;
        private long token;

        protected Patient(String id, String name, int age, boolean subsidyEligible) {
            if (id == null || id.isBlank()) throw new IllegalArgumentException("Patient ID is required");
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Patient name is required");
            validateAge(age);
            this.patientId = id;
            this.name = name;
            this.age = age;
            this.subsidyEligible = subsidyEligible;
        }

        protected Patient(String id, String name, int age) { this(id, name, age, false); }
        private static void validateAge(int age) {
            if (age < 0 || age > 120) throw new IllegalArgumentException("Age must be between 0 and 120");
        }
        public String getPatientId() { return patientId; }
        public String getName() { return name; }
        public int getAge() { return age; }
        public boolean isSenior() { return age >= 60; }
        public boolean isSubsidyEligible() { return subsidyEligible; }
        public long getToken() { return token; }
        public void setName(String name) {
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be blank");
            this.name = name;
        }
        public void setAge(int age) { validateAge(age); this.age = age; }
        public void assignToken(long token) {
            if (token <= 0 || this.token != 0) throw new IllegalStateException("Invalid or repeated token");
            this.token = token;
        }
        public abstract int calculatePriority();
        @Override public void notifyPatient(String message) {
            if (message == null || message.isBlank()) throw new IllegalArgumentException("Message required");
            System.out.println("Notification to " + name + ": " + message);
        }
        @Override public boolean equals(Object value) {
            if (this == value) return true;
            if (!(value instanceof Patient)) return false;
            return patientId.equals(((Patient) value).patientId);
        }
        @Override public int hashCode() { return Objects.hash(patientId); }
    }

    public static final class WalkInPatient extends Patient {
        public WalkInPatient(String id, String name, int age, boolean subsidy) {
            super(id, name, age, subsidy);
        }
        public WalkInPatient(String id, String name, int age) { this(id, name, age, false); }
        @Override public int calculatePriority() { return isSenior() ? 2 : 1; }
    }

    public static final class AppointmentPatient extends Patient {
        private final LocalDate requestedDate;
        private final LocalTime requestedTime;
        public AppointmentPatient(String id, String name, int age, LocalDate date, LocalTime time, boolean subsidy) {
            super(id, name, age, subsidy);
            this.requestedDate = Objects.requireNonNull(date, "Date required");
            this.requestedTime = Objects.requireNonNull(time, "Time required");
        }
        public LocalDate getRequestedDate() { return requestedDate; }
        public LocalTime getRequestedTime() { return requestedTime; }
        @Override public int calculatePriority() { return isSenior() ? 4 : 3; }
    }

    public static final class EmergencyPatient extends Patient {
        private final String reason;
        public EmergencyPatient(String id, String name, int age, String reason) {
            super(id, name, age, false);
            if (reason == null || reason.isBlank()) throw new IllegalArgumentException("Emergency reason required");
            this.reason = reason;
        }
        public String getReason() { return reason; }
        @Override public int calculatePriority() { return 5; }
    }

    public static final class Doctor {
        private final String doctorId, name, speciality;
        private final BigDecimal consultationFee;
        public Doctor(String id, String name, String speciality, BigDecimal fee) {
            if (id == null || id.isBlank() || name == null || name.isBlank())
                throw new IllegalArgumentException("Doctor ID and name are required");
            if (speciality == null || speciality.isBlank()) throw new IllegalArgumentException("Speciality required");
            if (!Payable.isValidAmount(fee)) throw new IllegalArgumentException("Fee cannot be negative or null");
            this.doctorId = id; this.name = name; this.speciality = speciality;
            this.consultationFee = fee.setScale(2, RoundingMode.HALF_UP);
        }
        public String getDoctorId() { return doctorId; }
        public String getName() { return name; }
        public String getSpeciality() { return speciality; }
        public BigDecimal getConsultationFee() { return consultationFee; }
    }

    public static final class Appointment {
        private final Patient patient;
        private final Doctor doctor;
        private final LocalDate date;
        private final LocalTime time;
        private final boolean teleConsultation;
        private final long token;
        public Appointment(Patient patient, Doctor doctor, LocalDate date, LocalTime time,
                           boolean teleConsultation, long token) {
            this.patient = Objects.requireNonNull(patient);
            this.doctor = Objects.requireNonNull(doctor);
            this.date = Objects.requireNonNull(date);
            this.time = Objects.requireNonNull(time);
            if (token <= 0) throw new IllegalArgumentException("Token must be positive");
            this.teleConsultation = teleConsultation;
            this.token = token;
        }
        public Patient getPatient() { return patient; }
        public Doctor getDoctor() { return doctor; }
        public LocalDate getDate() { return date; }
        public LocalTime getTime() { return time; }
        public boolean isTeleConsultation() { return teleConsultation; }
        public long getToken() { return token; }
        @Override public String toString() {
            return "token " + token + ", " + patient.getName() + ", " + date + " " + time
                    + (teleConsultation ? " (tele)" : "");
        }
    }

    public static final class Bill implements Payable {
        private final String patientId;
        private final BigDecimal baseFee, consultationFee, subsidy, total;
        private PaymentStatus status = PaymentStatus.UNPAID;
        public Bill(Patient patient, Doctor doctor, boolean tele, boolean applySubsidy) {
            Objects.requireNonNull(patient); Objects.requireNonNull(doctor);
            patientId = patient.getPatientId();
            baseFee = doctor.getConsultationFee();
            consultationFee = (tele ? baseFee.multiply(new BigDecimal("0.80")) : baseFee)
                    .setScale(2, RoundingMode.HALF_UP);
            subsidy = (applySubsidy && patient.isSubsidyEligible())
                    ? consultationFee.multiply(new BigDecimal("0.25")).setScale(2, RoundingMode.HALF_UP)
                    : new BigDecimal("0.00");
            total = consultationFee.subtract(subsidy).setScale(2, RoundingMode.HALF_UP);
        }
        @Override public BigDecimal calculateAmount() { return total; }
        public PaymentStatus getStatus() { return status; }
        public void markPaid() { status = PaymentStatus.PAID; }
        @Override public String toString() {
            return "Bill[patient=" + patientId + ", base=" + baseFee + ", consultation=" + consultationFee
                    + ", subsidy=" + subsidy + ", total=" + total + "]";
        }
    }
}
