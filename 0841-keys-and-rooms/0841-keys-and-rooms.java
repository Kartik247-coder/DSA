class Solution {
    public static void dfs(List<List<Integer>> list,int i,boolean[]vis){
        vis[i]=true;
        
        for(int ele:list.get(i)){
            if(!vis[ele]){
                dfs(list,ele,vis);
            }
        }
        return ;
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();

        boolean[] vis=new boolean[n];

        dfs(rooms,0,vis);

        for(int i=0;i<n;i++){
            if(!vis[i]) return false;
        }

        return true;
    }
}