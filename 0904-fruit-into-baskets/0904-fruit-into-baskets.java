class Solution {
    public int totalFruit(int[] arr) {
        int n=arr.length;

        int i=0,j=0;
        int ans=Integer.MIN_VALUE;

        Map<Integer,Integer> map=new HashMap<>();

        while(j<n){
            int ele=arr[j];

            map.put(ele,map.getOrDefault(ele,0)+1);

            while(i<n && map.size()>2){
                int freq=map.get(arr[i]);
                if(freq==1) map.remove(arr[i]);
                else map.put(arr[i],freq-1);
                i++;
            }

            ans=Math.max(ans,j-i+1);
            j++;
        }
        return ans;
    }
}