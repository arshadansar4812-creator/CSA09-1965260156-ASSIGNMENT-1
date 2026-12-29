# Q2 – Select Data Types and Represent the Data (4 marks)

| Data | Java type | Reason |
|---|---|---|
| Patient ID | `String` | may contain letters and leading zeroes |
| Age | `int` | whole-number range |
| Appointment date | `LocalDate` | calendar date |
| Appointment time | `LocalTime` | local time-of-day |
| Token | `long` | positive sequence with larger range than int |
| Consultation fee | `BigDecimal` | decimal-safe money arithmetic |
| Payment status | `enum PaymentStatus` | restricts state to defined values |

## Array / jagged-array design
```java
Doctor[] doctors = new Doctor[doctorCount];
LocalTime[][] slots = new LocalTime[doctorCount][];
Patient[][] waitingLists = new Patient[doctorCount][];
```
Each jagged row can have a different number of slots or waiting patients. Example: Dr Kumar → [09:00, 09:30, 10:00], Dr Nisha → [10:00, 10:30]. Dynamic `ArrayList` and `PriorityQueue` are used by the integrated implementation because the number of records changes.

## Validation and risks
Read console input as text using `Scanner.nextLine()`, then convert with `Integer.parseInt`, `LocalDate.parse` and `LocalTime.parse`. Catch conversion exceptions and reject invalid values. `double` can introduce binary floating-point rounding errors, so the integrated bill uses `BigDecimal`. A bounded `int` token counter can overflow; the service uses `long` and checks before incrementing.
