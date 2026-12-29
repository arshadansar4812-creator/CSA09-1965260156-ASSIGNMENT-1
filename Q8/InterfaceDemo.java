// Q8: Abstract class and multiple interface contracts.
interface Q8Notifiable { void notifyUser(); default String channel(){return "SMS";} }
interface Q8Payable { double amount(); static boolean valid(double n){return n>=0;} }
abstract class Q8Patient { abstract int priority(); }
class Q8RegisteredPatient extends Q8Patient implements Q8Notifiable,Q8Payable {
 public void notifyUser(){System.out.println(channel());} public double amount(){return 250.0;} int priority(){return 2;}
}
public class InterfaceDemo { public static void main(String[] args){Q8RegisteredPatient p=new Q8RegisteredPatient();p.notifyUser();System.out.println(Q8Payable.valid(p.amount()));} }
