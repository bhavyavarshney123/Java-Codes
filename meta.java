import java.util.*;
public class meta {
    public static void printHelloWorld(){
        System.out.println("Hello World");
        System.out.println("Hello World");
        System.out.println("Hello World");
    }
    public static int calculateSum(int num1,int num2){//parameters or formal parameters  define kiye gayr hai
        int sum=num1+num2;
        return sum;
    }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int b = sc.nextInt();
            int sum = calculateSum(a, b);//jo value pass ki hai usse arguements kehte hai (actual parameters) calling statement ke time pass ki jaati hai 
            System.out.println("The sum is: " + sum);
        }
    }
    

