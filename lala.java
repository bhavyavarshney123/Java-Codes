public class lala {
    public static void hollow(int totRow,int totCol){
        for(int i=1;i<=totRow;i++){
            for(int j=1;j<=totCol;j++ ){
                if(i==1||i==totRow||j==1||j==totCol){
                System.out.print("*");
                } else{
            System.out.print(" ");
            }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        // int n=5;
        // for(int i=0;i<=5;i++){
        //     System.out.print(" * ");
           
        //         System.out.print(" ");
            

        // }
       hollow(4, 4);

             
        }

    }
    

