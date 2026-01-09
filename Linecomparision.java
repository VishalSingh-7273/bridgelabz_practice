import java.util.*;
public class Linecomparision{
public static void main(String[] args){
    Scanner s1 = new Scanner(System.in);
    int x1,x2,y1,y2,x3,x4,y3,y4;
    double rl1,rl2;
    System.out.println("Enter the value of x1,y1,x2,y2,x3,y3,x4,y4");
    x1 = s1.nextInt();
    y1 = s1.nextInt();
    x2 = s1.nextInt();
    y2 = s1.nextInt();
    x3 = s1.nextInt();
    y3 = s1.nextInt();
    x4 = s1.nextInt();
    y4 = s1.nextInt();

    rl1=Math.sqrt(Math.pow(x2-x1,2) + Math.pow(y2-y1,2));
    rl2=Math.sqrt(Math.pow(x4-x3,2) + Math.pow(y4-y3,2));

    System.out.println("Length of Line 1: " + rl1);
    System.out.println("Length of Line 2: " + rl2);
        Double line1 = rl1;
        Double line2 = rl2;

        if (line1.equals(line2)) {
            System.out.println("Both lines are equal in length");
        } else {
            System.out.println("Lines are not equal in length");
        }

        int result = line1.compareTo(line2);
        if (result == 0) {
            System.out.println("Both lines are equal");
        } else if (result > 0) {
            System.out.println("Line 1 is greater than Line 2");
        } else {
            System.out.println("Line 1 is smaller than Line 2");
        }
    }
}
