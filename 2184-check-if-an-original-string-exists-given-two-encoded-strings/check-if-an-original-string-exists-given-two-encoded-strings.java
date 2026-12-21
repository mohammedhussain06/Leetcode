class Solution {
    private Boolean[][][] memo;
    private char[] c1, c2;
    private int n, m;

    public boolean possiblyEquals(String s1, String s2) {
        this.c1 = s1.toCharArray();
        this.c2 = s2.toCharArray();
        this.n = c1.length;
        this.m = c2.length;
        // diff ranges from -999 to +999, shifted by +1000 -> [0, 1999]
        this.memo = new Boolean[n + 1][m + 1][2000];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        // Base case: both strings finished
        if (i == n && j == m) {
            return diff == 0;
        }
        
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        // Case 1: Literal matching when both are aligned (diff == 0)
        if (i < n && j < m && diff == 0 && c1[i] == c2[j]) {
            if (dfs(i + 1, j + 1, 0)) {
                return memo[i][j][diff + 1000] = true;
            }
        }

        // Case 2: Advance i (when s1 is behind or aligned: diff <= 0)
        if (i < n && diff <= 0) {
            if (Character.isDigit(c1[i])) {
                int val = 0;
                for (int k = i; k < n && Character.isDigit(c1[k]); k++) {
                    val = val * 10 + (c1[k] - '0');
                    // s1 gains 'val' wildcards, increasing diff
                    if (dfs(k + 1, j, diff + val)) {
                        return memo[i][j][diff + 1000] = true;
                    }
                }
            } else if (diff < 0) {
                // Consume 1 wildcard from s2 using the literal c1[i]
                if (dfs(i + 1, j, diff + 1)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
        }

        // Case 3: Advance j (when s2 is behind or aligned: diff >= 0)
        if (j < m && diff >= 0) {
            if (Character.isDigit(c2[j])) {
                int val = 0;
                for (int k = j; k < m && Character.isDigit(c2[k]); k++) {
                    val = val * 10 + (c2[k] - '0');
                    // s2 gains 'val' wildcards, decreasing diff
                    if (dfs(i, k + 1, diff - val)) {
                        return memo[i][j][diff + 1000] = true;
                    }
                }
            } else if (diff > 0) {
                // Consume 1 wildcard from s1 using the literal c2[j]
                if (dfs(i, j + 1, diff - 1)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
        }

        return memo[i][j][diff + 1000] = false;
    }
}