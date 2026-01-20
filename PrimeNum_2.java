import java.util.Scanner;

/*Вводиться непорожня послідовність цілих чисел, допоки ми не введемо послідовно 3 нулі.
*Визначити кількість простих чисел в цій послідовності. 
*/

public class PrimeNum_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int count = 0;
        int zeros = 0;
        
        System.out.println("Введіть числа (3 нулі підряд для завершення):");
        
        while (true) {
            int num = sc.nextInt();
            
            if (num == 0) {
                zeros++;
                if (zeros == 3) {
                    break;
                }
            } else {
                zeros = 0;
                if (isPrime(num)) {
                    count++;
                }
            }
        }
        
        System.out.println("Кількість простих чисел: " + count);
        sc.close();
    }
    
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}