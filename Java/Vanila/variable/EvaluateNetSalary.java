package variable;

public class EvaluateNetSalary {
    public static void main (String[] arg){
        int basicSalary = 12000,
        da = basicSalary*12/100, 
        hra = 150, 
        ta = 120, 
        other = 450, 
        pf = basicSalary*14/100, 
        it = basicSalary*15/100;
        int netSalary = basicSalary + da + hra + ta + other - ( pf +it);
        System.out.println("Số net Salary là: "+ netSalary);
    }
}
