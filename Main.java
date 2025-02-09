// You are using Java
import java.util.*;
class Employee{
    protected double salary;
    protected int hour;
    public Employee(double salary, int hour){
        this.salary=salary;
        this.hour=hour;
    }
}
class Developer extends Employee{
    private static final double bonus=10.0;
    public Developer(double salary,int hour){
        super(salary,hour);
    }
    public double calc(){
        double sal=salary+((salary*bonus*hour)/100);
        return sal;
    }
    public void display(){
        System.out.printf("Rs. %.2f\n", calc());
    }
}
class Designer extends Employee{
    private static final double bonus=5.0;
    public Designer(double salary,int hour){
        super(salary,hour);
    }
    public double calc(){
        double sal=(salary*bonus*hour)/100;
        System.out.print(sal);
        return sal+salary;
    }
    public void display(){
        System.out.printf("Rs. %.2f\n", calc());
    }
}
public class Main{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        double s1=in.nextDouble();
        int d1=in.nextInt();
        double s2=in.nextDouble();
        int d2=in.nextInt();
        in.close();
        Developer developer=new Developer(s1,d1);
        Designer designer=new Designer(s2,d2);
        developer.display();
        designer.display();
        
    }
    
}