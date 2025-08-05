package assessment3;

import java.util.Scanner;

interface Taxable{
	double salestax =0.07;   //salestax is 7% so i convert 7/100 = 0.07  
	double incometax =0.105; //incometax is 10.5% so i convert 10.5/100 = 0.105
	void calcTax(); //abstaract class
}
//Employee class
class Employee implements Taxable{
	int id;
	String empname;
	int empsalary;
	//constructor
	Employee(int empId, String name, int salary){
		this.id=empId;
		this.empname =name;
		this.empsalary =salary;
	}
	//override abstract method
	public void calcTax() {
		double tax = empsalary * incometax;   //calculation
		System.out.println("Employee "+empname+" tax amount is: "+tax);
	}
}
//product class
class Product implements Taxable{
	int productid;
	int productprice;
	int productquantity;
	//constructor
	Product(int pid,int price,int quantity){
		this.productid = pid;
		this.productprice =price;
		this.productquantity=quantity;
	}
	//override a abstract method
	public void calcTax() {
		double tax = productprice * salestax; //calculation
		System.out.println("sales tax unit price of product is "+tax);
	}
}
//main class
public class DriverMain {
public static void main(String args[]) {
	Scanner input = new Scanner(System.in);
	//getting input from user for employee class
	System.out.println("Enter employee id ");
	int empid = input.nextInt();
	System.out.println("Enter employee name ");
	String empname= input.next();
	System.out.println("Enter employee salary per year");
	int empsalary = input.nextInt();
	Employee obj1= new Employee(empid,empname,empsalary);
	obj1.calcTax(); //call a method using object reference
	//getting input from user for product class
	System.out.println("Enter product id ");
	int pid=input.nextInt();
	System.out.println("Enter product price ");
	int pprice =input.nextInt();
	System.out.println("Enter product quantity");
	int pquantity = input.nextInt();
	Product obj2 = new Product(pid, pprice, pquantity);
	obj2.calcTax();//call a method using object reference
}
}
