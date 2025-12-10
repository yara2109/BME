package Condition_Statement;
import java.util.Scanner;

public class SalaryDeduction {
    public static void main(String[]args){
         Scanner sc = new Scanner (System.in);
         double baseSalary = 50000;
         System.out.print("Enter number of leave days:");
         int leave=sc.nextInt();
         System.out.print("Enter performance rating:");
         int rating=sc.nextInt();
         double leaveDeduction=0;
         if(leave>5) {
        	 leaveDeduction=(leave-5)*500;
         }
         double performanceDeduction=0;
         if(rating>=90) {
        	 performanceDeduction=0;
         }
         else if (rating>=75) {
        	 performanceDeduction=baseSalary*0.02;
         }else {
        	 performanceDeduction=baseSalary*0.05;
         }
         double finalSalary=baseSalary-leaveDeduction-performanceDeduction;
         System.out.println("FinalSalary:₹"+finalSalary);
         }
         
       
    }

