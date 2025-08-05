public class PinGenerator {
    public static void main(String[] args) {
        int num1 = 438, num2 = 275, num3 = 689;

        // Extract digits
        int h1 = (num1 / 100) % 10;
        int t1 = (num1 / 10) % 10;
        int o1 = num1 % 10;

        int h2 = (num2 / 100) % 10;
        int t2 = (num2 / 10) % 10;
        int o2 = num2 % 10;

        int h3 = (num3 / 100) % 10;
        int t3 = (num3 / 10) % 10;
        int o3 = num3 % 10;

        // Min for each digit place
        int minHundreds = Math.min(h1, Math.min(h2, h3));
        int minTens = Math.min(t1, Math.min(t2, t3));
        int minOnes = Math.min(o1, Math.min(o2, o3));

        // Max digit among all 9 digits
        int maxDigit = Math.max(Math.max(h1, Math.max(t1, o1)),
                        Math.max(Math.max(h2, Math.max(t2, o2)),
                                 Math.max(h3, Math.max(t3, o3))));

        // Construct PIN
        String pin = ("Rhe required String is " + maxDigit + minHundreds + minTens + minOnes);

        // Output the result
        System.out.println("Generated PIN: " + pin);
    }
}
