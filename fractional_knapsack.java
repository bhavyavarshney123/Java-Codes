public class fractional_Knapsack {
    public double fractional_Knapsack(int[]values,int[]weights,int W ){
        int n=values.length;
        double ratio[][] = new double[n];
        for(int i=0;i<n;i++){
            ratio[i] = (double)values[i]/weights[i];
        }
        for(int i=0;i<n;i++){
            int max=i;
            for(int j=i+1;j<n;j++){
                if(ratio[j]>ratio[max]){
                    max=j;
                }
            }
            int temp=ratio[i];
            ratio[i]=ratio[max];
            ratio[max]=temp;
        }
        int totalCost=0,currWt=0;
        for(int i=0;i<n;i++){
            if(currWt+weights[i]<=W){
                currWt+=weights[i];
                totalCost+=values[i];
            }else{
                int remaining=W-currWt;
                totalCost+=remaining*(ratio[i];
                break;
            }
        }
        return totalCost;
    }

    
}
