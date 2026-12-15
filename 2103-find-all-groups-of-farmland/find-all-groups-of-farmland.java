class Solution {
    void dfs(int[][] land, boolean[][] vis, int x, int y, int[] max) {
        int n = land.length;
        int m = land[0].length;

        vis[x][y] = true;

        max[0] = Math.max(max[0], x);
        max[1] = Math.max(max[1], y);

        int[][] dir = {{-1,0}, {1,0}, {0,-1}, {0,1}};

        for(int[] d : dir) {
            int nx = x + d[0];
            int ny = y + d[1];

            if(nx >= 0 && ny >= 0 && nx < n && ny < m
                && land[nx][ny] == 1 && !vis[nx][ny]) {

                dfs(land, vis, nx, ny, max);
            }
        }
    }

    public int[][] findFarmland(int[][] land) {
        ArrayList<int[]> ans = new ArrayList<>();

        int n = land.length;
        int m = land[0].length;

        boolean[][] vis = new boolean[n][m];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(vis[i][j] || land[i][j] == 0) continue;

                int[] max = {i, j};

                dfs(land, vis, i, j, max);

                ans.add(new int[]{i, j, max[0], max[1]});
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}