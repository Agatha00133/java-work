import java.util.Scanner;
public class FinancianlApplication{
public static void main (String[] args){
Scanner input = new Scanner(System.in);

System.out.println("Enter a Loan Amount: ");
double loanAmount = input.nextDouble();

System.out.println("Enter Numbers of years: ");
double years = input.nextDouble();

System.out.println("\nInterest Rate\tmonthly payment\tTotal payment");

for(double rate = 5.0;rate <=10.0;rate += 0.25){

double monthlyInteresRate = rate / 1200;

double months = years * 12;

double monthlyPayment = (loanAmount * monthlyInteresRate) / (1 - Math.pow(1 + monthlyInteresRate, -months));

double totalpayment = monthlyPayment * months;

System.out.printf("%.2f  \t\t %.2f  \t\t%.2f", rate, monthlyPayment, totalpayment);
System.out.println();
 

}
}
}
