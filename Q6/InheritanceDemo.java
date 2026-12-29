// Q6: Patient inheritance and super constructor.
abstract class Q6Patient { private final String id; Q6Patient(String id){this.id=id;} String getId(){return id;} abstract int priority(); }
class Q6WalkIn extends Q6Patient { Q6WalkIn(String id){super(id);} @Override int priority(){return 1;} }
class Q6Emergency extends Q6Patient { Q6Emergency(String id){super(id);} @Override int priority(){return 5;} }
public class InheritanceDemo { public static void main(String[] args){ Q6Patient p=new Q6Emergency("P9"); System.out.println(p.getId()+" priority="+p.priority()); } }
