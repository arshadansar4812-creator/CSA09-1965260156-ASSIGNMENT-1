// Q5: Static utility versus branch-specific instance state.
class Q5Branch { private int nextToken=1; int issueToken(){return nextToken++;} static boolean validAge(int age){return age>=0&&age<=120;} }
public class StaticLifecycleDemo { public static void main(String[] args){ Q5Branch a=new Q5Branch(), b=new Q5Branch(); System.out.println(a.issueToken()+" "+b.issueToken()+" "+Q5Branch.validAge(20)); } }
