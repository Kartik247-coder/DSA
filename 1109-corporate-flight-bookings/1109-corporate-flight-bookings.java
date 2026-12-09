class Solution {
    public int[] corpFlightBookings(int[][] arr, int n) {
        int[] ans=new int[n+1];
        int m=arr.length;

        for(int i=0;i<m;i++){
            int start=arr[i][0];
            int end=arr[i][1];
            int num=arr[i][2];

            ans[start]+=num;
            if(end+1<=n){
                  ans[end+1]+=-num;
            }
        }

        for(int i=1;i<=n;i++){
             ans[i]+=ans[i-1];
        }
        return Arrays.copyOfRange(ans, 1, n+1);
    }
}