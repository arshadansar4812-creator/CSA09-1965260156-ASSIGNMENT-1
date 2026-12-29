# Q10 – Integrate, Test and Adapt the System (12 marks)

## Integrated workflow
The application registers patients and assigns branch-local tokens, registers doctors, books appointments after conflict checks, queues patients by priority and arrival order, calculates bills, and prints a daily summary. Source is in `../src`.

## Test plan
See `evidence/test-cases.csv` for normal, boundary and invalid cases. See `evidence/expected-output.txt` for the sample run. Run the program and replace the expected column with your actual observations before submission.

## New requirement: tele-consultation and subsidy
**Decision: retain and extend.** Tele-consultation is a mode of an appointment, not a new patient category. Subsidy eligibility belongs to Patient; the calculation belongs to Bill. This avoids unnecessary subclasses and leaves queue priority independent of consultation mode.

Affected parts:
- Appointment: stores tele-consultation mode.
- Patient: stores subsidy eligibility.
- Bill: applies the sample tele reduction and subsidy.
- HealthCentreService: passes the mode and subsidy request through billing.

The sample policy applies a 20% tele reduction first, then a 25% subsidy to the reduced fee for eligible patients. For ₹300, tele fee = ₹240; with subsidy, final = ₹180. Rates are assumptions and must be confirmed by the centre.

## Limitations
This is an in-memory educational prototype; data is lost on exit. It is not suitable for real patient records. A production system needs secure authentication, privacy controls, database persistence, transactional booking, audit logging, stable queue ordering and a configurable fee policy. Run the program yourself and retain your own output/test evidence for assessment.
