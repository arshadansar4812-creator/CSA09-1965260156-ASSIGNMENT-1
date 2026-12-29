# Q6 – Build an Inheritance Hierarchy (4 marks)

```text
                 Patient (abstract)
                 /       |        \
       WalkInPatient AppointmentPatient EmergencyPatient
       priority 1/2     priority 3/4       priority 5
```

All subclasses inherit patient ID, name, age, token and subsidy eligibility. Each overrides `calculatePriority()`. AppointmentPatient adds date/time; EmergencyPatient adds a required reason. A subclass constructor calls `super(...)` first; then it validates and assigns its own fields.

Inheritance models stable “is-a” relationships and is appropriate for this assignment's patient categories. If categories or priority rules change frequently, composition with a configurable PriorityPolicy/PatientCategory would be more flexible. The prototype uses inheritance to demonstrate the required CO1 concepts.
