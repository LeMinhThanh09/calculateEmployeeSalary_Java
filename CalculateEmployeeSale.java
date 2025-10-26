import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class employee {
    String name;
    double salary;

    employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}
//-----------------------------------------------------------
public class CalculateEmployeeSale{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        IO.print("Enter employee code: ");
        int code = input.nextInt();
        //find name and hello
        employee ep = getInfEmployee(code);
        if (ep != null) {                       //if code have in database
        IO.println("Hello employee: " + ep.name);
        IO.println("Enter how many days working");
        int days = input.nextInt();
        String nameEmployee = ep.name;
        double salaryForThisEmployee = ep.salary;
        Calculate(nameEmployee, salaryForThisEmployee, days, input);//call calculate have the name, salary for this person, total days worked, and call input for enter
        } else {
            IO.print("Cannot found this EMPLOYEE");
        }
        
        input.close();
    }

    // hashmap for save information of each employee
    public static Map<Integer, employee> listOfEmployee() {
        Map<Integer, employee> danhSach = new HashMap<>();
        danhSach.put(1, new employee("Ann", 200.0));
        danhSach.put(2, new employee("TeeTee", 160));
        danhSach.put(3, new employee("Ken", 150.0));
        return danhSach;
    }

    // get information of each employee by their code
    public static employee getInfEmployee(int code) {
        Map<Integer, employee> danhSach = listOfEmployee();
        return danhSach.get(code);
    }



    public static void Calculate(String name, double salary, int days, Scanner input) {
        double totalSales = 0;//tổng tiền
        double finalSalary = 2;//tiền lương cuối cùng
        double salaryInAllDays = salary*days;//tiền lương chuẩn nếu làm ít hơn mức lương

        for (int i =1; i<=days; i++){
            IO.println("Enter total in day " + i + " ");
            double totalDay = input.nextDouble();
            totalSales= totalSales + totalDay;
        }
        IO.println("This is total sales: "+totalSales);
        double salaryAfterDivide = totalSales * 0.6;

        if(salaryAfterDivide > salaryInAllDays){
            finalSalary = salaryAfterDivide;
            IO.println("Because total sale out of total salary, so your paycheck'll be:  $"+finalSalary);
        }else if(salaryAfterDivide <= salaryInAllDays || totalSales <= salaryInAllDays){
            finalSalary = salaryInAllDays;
            IO.println("Because total sale not enough to divide, so your salary this paycheck will be: "+salary+ " * " +days+" = "+finalSalary);
        }
    }
}
//salary summary: each employee will have a fixed salary per day, for example TeeTee is $160/day.
//If the total amount they make during that same working day divided by 60/40
// (60 for them and 40 for the business owner)
//greater than their fixed salary multiplied by the number of days, then they will share with the business owner
//And if after dividing it is less than the daily fixed salary multiplied by the number of days, then they will receive that fixed amount.


//FOR EXAMPLE, TeeTee salary is 160, she working 1 day, that day her total sale was $268
//268*0.6=  160.8 -> out of her daily salary(160) so she get 160.8 in that paycheck.