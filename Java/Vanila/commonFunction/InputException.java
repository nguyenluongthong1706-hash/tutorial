package commonFunction;

import java.util.*;
public class InputException {
    
    private static Scanner input = new Scanner(System.in);

    public static int inputInt(){
        int inputNumber = -1;
        try{
            inputNumber = input.nextInt();
            input.nextLine();
        }catch(InputMismatchException e){
            throw e;
        }
        return inputNumber;
    }
}
