import java.util.*;

public class primeCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter starting number: ");
        int x = sc.nextInt();
        System.out.print("Enter ending number: ");
        int y = sc.nextInt();
        
        int primeCount = 0;
        System.out.println("Prime numbers between " + x + " and " + y + ":");
        
        for (int i = x; i <= y; i++) {
            if (isPrime(i)) {
                System.out.print(i + " "); 
                primeCount++;
            }
        }

        System.out.println("\nTotal prime numbers = " + primeCount);
    }
    static boolean isPrime(int num) {
        if (num <= 1) return false; 
        for (int j = 2; j <= Math.sqrt(num); j++) {
            if (num % j == 0) 
            return false; 
        }
        return true; 
    }
}
