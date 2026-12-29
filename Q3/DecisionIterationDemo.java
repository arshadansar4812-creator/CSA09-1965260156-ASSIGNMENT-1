// Q3: Decision logic and finite iteration.
public class DecisionIterationDemo {
 public static void main(String[] args) {
  boolean[] booked={true,false,true}; int free=-1;
  for(int i=0;i<booked.length;i++){ if(booked[i]) continue; free=i; break; }
  if(free>=0) System.out.println("Free slot index: "+free); else System.out.println("No slot available");
 }
}
