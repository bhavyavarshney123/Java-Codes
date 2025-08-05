public class primeUsingFunc {
    // public static boolean isPrime(int n){
    //     boolean isPrime =true;
    //     if(n<=1){
    //         return false;
    //     }
    //     for(int i=2;i<=n-1;i++){
    //         if(n%i==0){
    //             isPrime = false;
    //             break;
    //         }
            

    //     }
    //     return isPrime;
    // }
    public static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void primesInRange(int n){
        for(int i=2;i<=n;i++){
            if(isPrime(i)){
                System.out.print(i + " ");
            }

        }
        System.out.println();


    }
    public static void binToDec(int binNum){
        int pow=0;
        int decNum=0;
        while(binNum>0){
            int lastDigit=binNum%10;
            decNum=decNum+(lastDigit *(int)Math.pow(2,pow));
            pow++;
            binNum=binNum/10;
           
    }
        System.out.println("The decimal number is " +decNum);
    }
    public static int decTobin(int decNum){
        int binNum=0;
        int pow=0;
        while(decNum>0){
            int lastDigit=decNum%2;// Get the last digit 2 se divide karne par
            // System.out.println("The last digit is " +lastDigit);
            // Add the last digit to the binary number at the correct position
            binNum=binNum+(lastDigit * (int)Math.pow(10,pow));
            pow++;
            decNum=decNum/2;
        }
        System.out.println("The binary number is " +binNum);
        return binNum;
    }


    public static void main(String[] args) {
       // System.out.println("the number is " +isPrime(2));
        binToDec(111);
        decTobin(7);
    }
}
