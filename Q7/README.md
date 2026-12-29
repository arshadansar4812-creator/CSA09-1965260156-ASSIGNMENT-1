# Q7 – Override Behaviour and Use Polymorphism (4 marks)

`Patient` declares abstract `calculatePriority()`; each subtype overrides it. A `Patient[]` can hold different concrete patient objects:

```java
Patient[] queue = {
  new WalkInPatient("P1", "Asha", 30, false),
  new AppointmentPatient("P2", "Bala", 65, LocalDate.now(), LocalTime.NOON, false),
  new EmergencyPatient("P3", "Chitra", 40, "Urgent")
};
for (Patient p : queue) System.out.println(p.calculatePriority());
```

When the third element is reached, the reference type is Patient but the runtime object is EmergencyPatient; dynamic dispatch calls the emergency override and returns 5.

Compile-time overloading uses the same method name with different parameter lists. Runtime overriding replaces inherited behaviour with the same signature. `@Override` lets the compiler verify the override. `final` prevents a class from being subclassed or a method from being overridden. `equals()` defines logical equality (patient ID); `hashCode()` must agree for equal objects so hash-based collections behave correctly.
