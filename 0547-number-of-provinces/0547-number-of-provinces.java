class Solution {
    public static void dfs(int[][]arr,int i ,boolean[] vis){
        vis[i]=true;

        for(int t=0;t<arr.length;t++){
            if(arr[i][t]==1 && !vis[t]){
                dfs(arr,t,vis);
            } 
        }

        return ;
    }
     
    public int findCircleNum(int[][] arr) {
        int n=arr.length;
        boolean[] vis=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs(arr,i,vis);
                count++;
            }
        }
        return count;
    }
}