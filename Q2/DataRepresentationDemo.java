// Q2: Suitable types and a jagged array for different doctor schedules.
import java.time.LocalTime;
public class DataRepresentationDemo {
 public static void main(String[] args) {
  String patientId="P001"; int age=30; long token=1001L;
  LocalTime[][] slots={{LocalTime.of(9,0),LocalTime.of(9,30)},{LocalTime.of(10,0)}};
  System.out.println(patientId+" age="+age+" token="+token+" doctor-2-slots="+slots[1].length);
 }
}
