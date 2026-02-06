package variable;
import java.util.*;
public class GetDataFromKeyboard {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("What your name?");
        String name = input.nextLine();
        System.out.print("How old are you?");
        int old =-1;
        do{
            try{
                old = input.nextInt();
            }catch(InputMismatchException e){
                System.out.print("Please enter the number for this field!");
            }finally{
                input.nextLine();
            }
        }while(old <0 || old >150 );
        System.out.print("Please enter the place where you live?");
        String place = input.nextLine();
        System.out.println("Your infomation: Name "+ name + ", TOld " + old +" years old, Place "+ place);
        input.close();
    }
}