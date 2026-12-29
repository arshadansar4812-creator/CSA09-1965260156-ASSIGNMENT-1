// Q7: Overloading and runtime overriding.
abstract class Q7Patient { abstract int priority(); }
class Q7WalkIn extends Q7Patient { @Override int priority(){return 1;} }
class Q7Emergency extends Q7Patient { @Override int priority(){return 5;} }
public class PolymorphismDemo {
 static void show(Q7Patient p){System.out.println(p.priority());}
 static void show(Q7Patient p,String label){System.out.println(label+": "+p.priority());}
 public static void main(String[] args){Q7Patient[] q={new Q7WalkIn(),new Q7Emergency()};for(Q7Patient p:q)show(p);show(q[1],"Emergency");}
}
