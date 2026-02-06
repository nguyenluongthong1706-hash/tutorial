package iteration;
import commonFunction.*;
public class Fibonaccy {
    public static void main (String[]args){
        int init = 0, late=1, quence;
        System.out.print("Plese enter the end of the Fibonaccy!");
        int n = InputException.inputInt();
        while(true){
            System.out.print(late);
            quence = late + init;
            init = late;
            late =quence;
            if (late >n) {
                 break;
            }
            System.out.print(", ");
        }
    }
}
