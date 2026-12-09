class Solution {
    public int maxSatisfied(int[] arr, int[] g, int k) {
        int n=arr.length;
        int ans=0;
        int temp=0;
        

        for(int t=0;t<n;t++){
            if(g[t]!=1){
                ans+=arr[t];
            }
        }
        int i=0;

        for(int t=0;t<k;t++){
            if(g[t]==1){
                temp+=arr[t];
            }
        }

        int max=temp;

        for(int j=k;j<n;j++){
            if(g[j-k]==1) temp-=arr[j-k];
            if(g[j]==1) temp+=arr[j];
            max=Math.max(temp,max);
        }
        
        return ans+max;
    }
}