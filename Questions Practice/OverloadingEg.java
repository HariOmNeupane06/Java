/*
Write a Java program to create a class called Calculator.

Requirements:
1. Create a method called add() that takes two integers and returns their sum.
2. Overload the add() method to take three integers and return their sum.
3. Overload the add() method to take two double values and return their sum.
4. Call all three methods inside the main() method and print the results.
 */
 //  method overloading 
class Calculator{
    int sum=0;
    public int add(int x, int y){
        return x + y ; 
    }
public int add(int x, int y, int z){
    return x+y+z;
}
public double add(double x, double y){
    return x + y;
}

}

public class OverloadingEg {
  public static void main(String[] args) {
     Calculator c =  new Calculator();
  
        System.out.println(c.add(5, 10));        
        System.out.println(c.add(5, 10,15));        
        System.out.println(c.add(5.5, 2.5)); 
   
  }
}
