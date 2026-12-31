class Solution {

    int[] ind;
    boolean[] vis;
    ArrayList<Integer>[] map;
    int[] dp;

    public int maxProfit(int n, int[][] edges, int[] score) {

        ind = new int[n];
        vis = new boolean[n];
        map = new ArrayList[n];

        dp = new int[1 << n];
        Arrays.fill(dp, -1);

        for(int i = 0; i < n; i++){
            map[i] = new ArrayList<>();
        }

        for(int[] e : edges){
            int a = e[0];
            int b = e[1];

            map[a].add(b);
            ind[b]++;
        }

        return findMaxSoln(score, 1, 0);
    }

    private int findMaxSoln(int[] score, int curr, int mask) {

        if(curr > score.length) return 0;

        if(dp[mask] != -1) return dp[mask];

        int ans = 0;

        for(int i = 0; i < score.length; i++){

            if(ind[i] == 0 && !vis[i]){

                vis[i] = true;

                for(int next : map[i]){
                    ind[next]--;
                }

                int temp = curr * score[i] +
                           findMaxSoln(score, curr + 1, mask | (1 << i));

                ans = Math.max(ans, temp);

                for(int next : map[i]){
                    ind[next]++;
                }

                vis[i] = false;
            }
        }

        return dp[mask] = ans;
    }
}