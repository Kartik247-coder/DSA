class Solution {
    public boolean isAnagram(String s, String t) {
        int n=s.length();
        int m=t.length();
        if(m!=n) return false;
        char[] s1=s.toCharArray();
        char[] s2=t.toCharArray();

        Arrays.sort(s1);
        Arrays.sort(s2);

        String str1=new String(s1);
        String str2=new String(s2);

        return str1.equals(str2);
    }
}