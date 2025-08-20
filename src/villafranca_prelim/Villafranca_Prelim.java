
package villafranca_prelim;

import java.util.Scanner;

public class Villafranca_Prelim {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Prelim score: ");
        float prelim = sc.nextInt();
        System.out.print("Enter Midterm score: ");
        float midterm = sc.nextInt();
        
        float average = (prelim + midterm) / 2;
        
        System.out.println("");
        
        System.out.println("Total average: " + String.format("%,.2f", average));
        
    }
    
}
