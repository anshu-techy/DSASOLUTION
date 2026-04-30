import java.util.Scanner;
public class Switch {
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
         System.out.println("please enter a fruit name:");
        String  fruit = in.next();
       
switch(fruit){
       
case "mango":
    System.out.println("king of mango");
    break;
    case "orange":
    System.out.println("king of orange");
    break;
    case "grapes":
    System.out.println("king of grapes");
    break;
    case "banana":
    System.out.println("king of banana");
    break;
default:
    System.out.println("please enter a vaild fruit");

}
    }
}
