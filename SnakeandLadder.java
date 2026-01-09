import java.util.*;
public class SnakeandLadder {
    public static void main(String[] args) {
    int target = 100;
    int dicecount = 0;
    int pos = 0;
    Random r = new Random();
    while (pos < target) {
    dicecount++;
    int dice = r.nextInt(6) + 1;
    System.out.println("Dice number: " + dice);
    int option = r.nextInt(3);
    int newpos = pos;
        if (option == 0) {
            System.out.println("NO PLAY");
        }
        else if (option == 1) {
            System.out.println("LADDER");
            newpos = pos + dice;
         }
        else if (option == 2) {
            System.out.println("SNAKE");
            newpos = pos - dice;
        }
        if (newpos < 0) {
            newpos = 0;
        }
        if (newpos <= target) {
            pos = newpos;
        } else {
            System.out.println("Move exceeds 100, stay at same position");
        }
        System.out.println("Player position: " + pos);
        System.out.println();
    System.out.println("PLAYER WON!");
    System.out.println("Total dice rolls: " + dicecount);
    }
    }
}