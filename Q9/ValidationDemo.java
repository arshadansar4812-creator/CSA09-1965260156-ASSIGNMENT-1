// Q9: Encapsulation and validation of fields.
class Q9Patient { private String id; private int age;
 Q9Patient(String id,int age){setId(id);setAge(age);}
 public void setId(String id){if(id==null||id.isBlank())throw new IllegalArgumentException("ID required");this.id=id;}
 public void setAge(int age){if(age<0||age>120)throw new IllegalArgumentException("Age must be 0..120");this.age=age;}
 public String getId(){return id;} public int getAge(){return age;}
}
public class ValidationDemo { public static void main(String[] args){Q9Patient p=new Q9Patient("P10",40);System.out.println(p.getId()+" "+p.getAge());} }
