class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        Boolean[][][] memo = new Boolean[n1 + 1][n2 + 1][2000];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (i == n1 && j == n2) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean res = false;

        if (diff == 0 && i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)
                && Character.isLetter(s1.charAt(i))) {
            res = dfs(s1, s2, i + 1, j + 1, 0, memo);
        }

        if (!res && j < n2 && diff > 0) {
            if (Character.isLetter(s2.charAt(j))) {
                res = dfs(s1, s2, i, j + 1, diff - 1, memo);
            } else {
                int val = 0;
                for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                    val = val * 10 + (s2.charAt(k) - '0');
                    if (dfs(s1, s2, i, k + 1, diff - val, memo)) {
                        res = true;
                        break;
                    }
                }
            }
        }

        if (!res && i < n1 && diff <= 0) {
            if (Character.isLetter(s1.charAt(i))) {
                if (diff < 0) {
                    res = dfs(s1, s2, i + 1, j, diff + 1, memo);
                }
            } else {
                int val = 0;
                for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                    val = val * 10 + (s1.charAt(k) - '0');
                    if (dfs(s1, s2, k + 1, j, diff + val, memo)) {
                        res = true;
                        break;
                    }
                }
            }
        }

        if (!res && diff == 0 && i < n1 && j < n2
                && Character.isLetter(s1.charAt(i)) && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, -val, memo)) {
                    res = true;
                    break;
                }
            }
        }

        memo[i][j][diff + 1000] = res;
        return res;
    }
}