package variable;
import java.util.*;
public class CircleArea {
    public static void main(String[] arg){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the radius follow cm");
        float radius = -1;
        do{
            try{
                radius = input.nextFloat();
            }catch( InputMismatchException e){
                System.out.println("Please enter the radius with number type!");
            }finally{
                input.nextLine();
            }
        }while (radius <1);
        System.out.print("The area of the circle with the radius "+radius+" is "+ Math.sqrt(radius)*Math.PI + "cm^2");
        input.close();
    }
}
