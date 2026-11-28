import java.util.*;

class Solution {
    public static List<String> list;

    public static void sol(int n, int open, int close, String ans) {
        if (open > n || close > open) {
            return;
        }

        if (open == n && close == n) {
            list.add(ans);
            return;
        }

        if (open < n) {
            sol(n, open + 1, close, ans + '(');
        }

        if (close < open) {
            sol(n, open, close + 1, ans + ')');
        }
    }

    public List<String> generateParenthesis(int n) {
        list = new ArrayList<>();
        sol(n, 0, 0, "");
        return list;
    }
}