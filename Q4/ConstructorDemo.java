// Q4: Constructor overloading, this and super.
class Q4Person { private final String name; Q4Person(String name){this.name=name;} String getName(){return name;} }
class Q4Patient extends Q4Person { private final int age; Q4Patient(String name){this(name,0);} Q4Patient(String name,int age){super(name);this.age=age;} int getAge(){return age;} }
public class ConstructorDemo { public static void main(String[] args){ Q4Patient p=new Q4Patient("Arun",35); System.out.println(p.getName()+" "+p.getAge()); } }
