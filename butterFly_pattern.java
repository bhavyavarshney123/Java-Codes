
public class butterFly_pattern{
    
      public static void main(String[] args) {
        int j = 6;
        int l = 0;

        for (int i = 1; i < 5; i++) {
            // "" * i has no effect; we only print spaces
            
                System.out.println("*".repeat(i)+" ".repeat(j)+"*".repeat(i));
            
            j -= 2;
        }

        for (int k = 4; k > 0; k--) {
            // "" * l has no effect; we only print spaces
            
            System.out.println("*".repeat(k)+" ".repeat(l)+"*".repeat(k));
            l += 2;
        }
    }
    
}
