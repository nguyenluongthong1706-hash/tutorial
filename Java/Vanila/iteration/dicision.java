package iteration;
import java.util.*;
import commonFunction.*;
public class dicision {
    public static void main(String[] args){
        int number1 =-1, number2=-1;
        do{
            System.out.print("Enter the first number: ");
            try{
                number1= InputException.inputInt();
            }catch(InputMismatchException e){
                System.out.println("Enter again with the number! ");
            }
            System.out.print("Enter the second number: ");
            try{
                number2= InputException.inputInt();
            }catch(InputMismatchException e){
                System.out.println("Enter again with the number! ");
            }
        }while(number1 < 0 || number2 <0);
        int productOfTwoNumber = number1*number2;
        if(productOfTwoNumber <1000){
            System.out.println("The result is less than 1000");
        }else if(productOfTwoNumber > 1000){
            System.out.println("The result is greater than 1000");
        }else{
            System.out.println("The result is equal to 1000");
        }
    }
}
