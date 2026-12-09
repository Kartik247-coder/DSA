class Solution {
    public int maximumSum(int[] arr) {
        int n=arr.length;
        int nod=arr[0];
        int ond=Integer.MIN_VALUE;
        int res=Integer.MIN_VALUE;

        if(n==1) return arr[0];

        for(int i=1;i<n;i++){
            int prev=nod;
            nod=Math.max(arr[i],nod+arr[i]);
            int v2=0;
            if(ond==Integer.MIN_VALUE){
                v2=arr[i];
            }
            else v2=ond+arr[i];
            ond=Math.max(v2,prev);
            res=Math.max(res,Math.max(ond,nod));
        }
        return res;

    }
}