# Q1 – Analyse the Problem and Identify Objects (4 marks)

## Inputs and outputs
**Inputs:** patient ID/name/age/category; doctor ID/name/speciality/fee; requested date/time; emergency and senior status; consultation mode; subsidy eligibility; registrations and bookings.

**Outputs:** registration confirmation and token; doctor/slot information; booking confirmation or conflict message; next patient by priority; itemised bill; daily counts for registrations, appointments and waiting patients.

## Candidate classes
| Entity/class | Key attributes | Responsibilities | Why required |
|---|---|---|---|
| Patient (abstract) | ID, name, age, token, subsidy eligibility | validate identity, expose priority contract, notify | shared patient state |
| WalkInPatient | inherited patient data | ordinary walk-in priority | represents unscheduled visits |
| AppointmentPatient | date, time | scheduled-patient priority | represents booked visits |
| EmergencyPatient | emergency reason | highest priority | urgent cases |
| Doctor | ID, name, speciality, fee | provide doctor details | doctor and fee information |
| Appointment | patient, doctor, date/time, mode, token | represent a confirmed booking | links patient and doctor |
| Bill | fee, discount, total, payment state | calculate and display amount | separates billing from patient |
| HealthCentreService | branch, collections, token counter | register, book, queue, bill, summary | coordinates workflow |

An **entity** is an identifiable object (Patient, Doctor). An **attribute** describes it (age, speciality). An **operation** is behaviour (register(), calculatePriority()).

## Business rules and assumptions
1. Token numbers are positive and unique within each branch; they increase sequentially.
2. A doctor cannot have two bookings at the same date and time. A conflict is rejected.
3. Emergency patients have the highest priority. Appointment patients rank above ordinary walk-ins; senior citizens receive higher priority within their category.
4. Equal-priority patients are served in arrival order.
5. IDs/names cannot be blank; age is 0–120; fees cannot be negative; required date/time values cannot be null.
6. Fee reductions are configurable assumptions in this prototype, not official rates.

The integrated implementation is in `../src`. The service owns token allocation and conflict checks; the model classes represent the entities.
