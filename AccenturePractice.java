public class AccenturePractice {
    //Check whether the string is palindrome 
    public static boolean isPall(String s){
        int i=0;int j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
                
            }
            i++;
            j--;

        }
        return true;
    }
    public static void main(String[] args) {
       System.out.println(isPall("mam"));
        
    }
    
}
