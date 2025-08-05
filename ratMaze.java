import java.util.*;
public class ratMaze {
    static class Choice{
        int dx,dy;
        String dname;
        Choice(int dx, int dy, String dname){
            this.dx = dx;
            this.dy = dy;
            this.dname = dname;
        }
    }
        public static List<String> rtM(int arr[][],int n){
            List<String> res= new ArrayList<>();
            StringBuilder paths=new StringBuilder();

            List<Choice> choices=Arrays.asList(
                new Choice(1, 0, "D"), // Down
                new Choice(0, 1, "R"), // Right
                new Choice(-1, 0, "U"), // Up
                new Choice(0, -1, "L")  // Left
            );
            if(arr[0][0] == 1){
                helper(0,0,n,arr,choices,res,paths);
                return res;
            }
            return res; // If starting point is blocked

    }
    public static boolean isSolved(int x, int y, int n){
        if(x == n-1 && y == n-1 ){
            return true;
        }
        return false;
    }
    public static  boolean isValid(int x,int y,int n,int arr[][]){
        return x>=0 && x<n && y>=0 && y<n && arr[x][y] == 1;
    }
    public  static void helper(int x,int y,int n,int arr[][],List<Choice> choices,List<String> res,StringBuilder paths){
        if(isSolved(x,y,n)){
            res.add(paths.toString());
            return;
        }
        for(Choice c : choices){
            int newX=x+c.dx;
            int newY=y+c.dy;
            if(isValid(newX,newY,n,arr)){
                paths.append(c.dname);
                arr[x][y] = 0; // Mark as visited
                helper(newX, newY, n, arr, choices, res, paths);
                arr[x][y] = 1; // Backtrack
                paths.deleteCharAt(paths.length() - 1); // Remove last character


            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[][] = new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        List <String> paths=rtM(arr,n);
        for(String ele: paths){
            System.out.println(ele);
        }
        
    }
    
}
