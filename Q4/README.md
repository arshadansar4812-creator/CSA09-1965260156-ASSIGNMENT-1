# Q4 – Design Classes, Objects and Constructors (4 marks)

The model contains Patient, Doctor, Appointment and Bill. Appointment associates one patient with one doctor and a date/time. HealthCentreService coordinates them.

## Relationship sketch
```text
Patient (abstract)
  |-- WalkInPatient
  |-- AppointmentPatient
  |-- EmergencyPatient

Doctor 1 -------- 0..* Appointment 0..* -------- 1 Patient
Appointment -------- Bill (billing is created for a consultation)
```

## Constructor example
```java
Patient p = new WalkInPatient("P101", "Arun", 67, false);
Doctor d = new Doctor("D01", "Dr. Kumar", "General Medicine",
                      new BigDecimal("300.00"));
Appointment a = new Appointment(p, d, LocalDate.now(),
                      LocalTime.of(10, 30), false, p.getToken());
```

Constructors validate required values before the object is usable. Subclass constructors call `super(...)` to initialise common patient fields. `this` refers to the current object's fields or another constructor in the same class. Constructor overloading is demonstrated by the Patient subtype convenience constructor and the full constructor in the model. Null object references are rejected using `Objects.requireNonNull`.
