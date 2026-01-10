import java.util.*;
public class Switch{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number one: ");
        int num=sc.nextInt();
        System.out.println("Enter the number two: ");
        int num2=sc.nextInt();
        System.out.println("enter ypur choice 1. Addition 2. Subtraction 3. Multiplication 4. Division");
        int ch = sc.nextInt();
        switch(ch){
            case 1:
                int sum=num+num2;
                System.out.println("Addition: " + sum);
                break;
            case 2:
                int sub=num-num2;
                
                System.out.println("Subtraction: " + sub);
                break;
            case 3:
                int mul=num*num2;
                System.out.println("Multiplication: " + mul);
                break;
            case 4:
                if(num2!=0){
                    double div=(double)num/num2;
                    System.out.println("Division: " + div);
                }
               else{
                    System.out.println("Cannot divide by zero");
                }
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}