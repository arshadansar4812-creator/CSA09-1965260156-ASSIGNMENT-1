// Q1: Candidate entities, attributes and responsibilities.
class Q1Patient { String id, name; int age; Q1Patient(String id, String name, int age) { this.id=id; this.name=name; this.age=age; } }
class Q1Doctor { String id, speciality; Q1Doctor(String id, String speciality) { this.id=id; this.speciality=speciality; } }
class Q1Appointment { Q1Patient patient; Q1Doctor doctor; Q1Appointment(Q1Patient p,Q1Doctor d){patient=p;doctor=d;} }
public class HealthCentreEntities { public static void main(String[] args) { Q1Patient p=new Q1Patient("P1","Asha",30); Q1Doctor d=new Q1Doctor("D1","General Medicine"); new Q1Appointment(p,d); System.out.println(p.name+" -> "+d.speciality); } }
