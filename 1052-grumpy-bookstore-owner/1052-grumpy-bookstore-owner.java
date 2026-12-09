class Solution {
    public int maxSatisfied(int[] arr, int[] g, int k) {
        int n=arr.length;
        int ans=0;
        

        for(int t=0;t<n;t++){
            if(g[t]!=1){
                ans+=arr[t];
            }
        }
        int i=0;

        while(i<n && g[i]!=1) i++;
        
        int max=ans;
        while(i<n){
           int temp =arr[i];
           for(int j=i+1;j<i+k && j<n ;j++){
            if(g[j]==1) temp+=arr[j];
           }

           max=Math.max(ans+temp,max);

           i++;
           
           while(i<n && g[i]!=1) i++;

        }
        return max;
    }
}