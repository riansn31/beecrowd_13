/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Main;
import java.util.Scanner;
/**
 *
 * @author rians
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        
        int maiorAB = ((A + B + Math.abs(A-B))/2);
        int maior =  ((maiorAB + C + Math.abs(maiorAB-C))/2);
        
        System.out.println(maior + " eh o maior");
    }
}
