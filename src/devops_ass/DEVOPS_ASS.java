
package devops_ass;
import java.util.Scanner;
public class DEVOPS_ASS {

    public void OddEven(long num){
        long number = num;
        
        if ( number % 2 == 0){
            System.out.println("Odd Number!!");
        } else if ( number % 2 != 0 ){
            System.out.println("Even Number!!");
        }
       
    }
   
    public static void main(String[] args) {
        
        DEVOPS_ASS users = new DEVOPS_ASS();
        Scanner inp = new Scanner(System.in);
        
        System.out.println("------------ Menu --------------");
       // System.out.println("*****Kindly Enter Your Choice*****");
        System.out.println("***1. Odd or Even ***");
        System.out.println("***2. Exit ****");
        int choice = inp.nextInt();
        
        if ( choice == 1 ) {
            System.out.println("Kindly Enter A Random Number: ");
            int num = inp.nextInt();

            users.OddEven(num=num);
        } else if (choice == 2){
            System.out.println("Thank You !");
        }
    }
}
