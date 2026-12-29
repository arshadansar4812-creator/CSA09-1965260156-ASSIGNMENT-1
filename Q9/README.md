# Q9 – Apply Encapsulation, Packages and Validation (6 marks)

## Package structure
```text
src/
  model/Models.java
  service/HealthCentreService.java
  app/Main.java
```

The `model` package owns domain state, `service` coordinates registration/booking/queue/billing, and `app` contains the entry point. Fields are private; public methods expose only safe operations. Constructors and setters reject blank IDs/names, ages outside 0–120, negative fees and null dates/times. The booking service checks doctor/date/time conflicts before storing a booking.

Encapsulation prevents callers from directly changing token numbers, fees or appointment fields into inconsistent values. A controlled method validates the requested change before committing it. The package separation also reduces unnecessary access between unrelated parts of the program.
