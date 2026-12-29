# CSA09 – Programming in Java | Assignment 1 (CO1)

**Project:** Community Health-Centre Appointment and Queue Management System  
**Student:** ARSHAD ANSAR.S  
**Register number:** 1965260156  
**Session:** HS1 Dec – Mar 2027 (UG) · **Slot:** D  
**Faculty:** Mary Agnes  
**Repository:** https://github.com/arshadansar4812-creator/CSA09-1965260156-ASSIGNMENT-1

## Requirements
- Java 11 or later (uses standard Java APIs only).
- Answer folders Q1 through Q10 are arranged below.
- Integrated implementation is under `src/model`, `src/service`, and `src/app`.

## Compile and run
From the repository root:

```bash
javac -d out src/model/Models.java src/service/HealthCentreService.java src/app/Main.java
java -cp out app.Main
```

On Windows PowerShell, the same commands work if JDK 11+ is on PATH.

## Question index
| Folder | Topic |
|---|---|
| Q1 | Problem analysis and objects |
| Q2 | Data types and data representation |
| Q3 | Decision and iteration pseudocode |
| Q4 | Classes, objects and constructors |
| Q5 | Static members and object life cycle |
| Q6 | Inheritance hierarchy |
| Q7 | Overriding and polymorphism |
| Q8 | Abstraction and interfaces |
| Q9 | Encapsulation, packages and validation |
| Q10 | Integrated application, testing and adaptation |

## Important verification note
The sample data and expected results are provided for learning and testing. **Run the program yourself**, compare the actual console output with `Q10/evidence/expected-output.txt`, record your own observed results, and add your own screenshots or terminal transcript before submission. Do not describe expected output as personally observed evidence until you have run it.

## Design assumptions
The sample fee policy uses a 20% tele-consultation reduction followed by a 25% subsidy on the reduced fee when the patient is eligible and subsidy is requested. These are illustrative assumptions, not official healthcare rates. Emergency patients receive the highest queue priority; ties are resolved by arrival order.
