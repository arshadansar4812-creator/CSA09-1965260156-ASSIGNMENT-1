# Q3 – Develop the Decision and Iteration Logic (4 marks)

## (a) Allocate the next available appointment slot
```text
ALGORITHM AllocateAppointment(patient, doctor, date, requestedTime)
  IF patient IS NULL OR doctor IS NULL OR date IS NULL OR requestedTime IS NULL THEN
    RETURN INVALID_REQUEST
  ENDIF
  FOR EACH slot IN doctor.availableSlots(date)
    IF slot IS NOT requestedTime THEN
      CONTINUE
    ENDIF
    IF slot IS NOT BOOKED THEN
      CREATE appointment
      ASSIGN next unique token
      STORE appointment
      RETURN appointment
    ENDIF
  ENDFOR
  DISPLAY "No slot available"
  RETURN NO_SLOT
END ALGORITHM
```

## (b) Select the next patient
```text
ALGORITHM SelectNextPatient(waitingQueue)
  IF waitingQueue IS EMPTY THEN
    RETURN NO_PATIENT
  ENDIF
  selected <- patient with highest priority
  IF priorities are equal THEN
    selected <- patient with earliest arrival sequence
  ENDIF
  REMOVE selected FROM waitingQueue
  RETURN selected
END ALGORITHM
```

## Control-flow reasoning
- `if–else`: validate input, detect conflicts and compare priority.
- `switch`: suitable for a fixed enum such as payment status.
- `break`: exits a loop once a free slot is found.
- `continue`: skips a booked or irrelevant slot.
- `return`: ends a method and reports a result.
- Both loops visit finite collections; empty queue/no slot are explicit boundary cases.
