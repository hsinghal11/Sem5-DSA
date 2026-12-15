class Solution {
    public int[][] findFarmland(int[][] land) {
        ArrayList<int[]> ans = new ArrayList<>();
        Queue<int[]> q = new LinkedList<>();
        int n = land.length;
        int m = land[0].length;
        boolean[][] vis = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (vis[i][j] || land[i][j] == 0) continue;

                q.add(new int[] { i, j });
                int maxRow = i;
                int maxCol = j;
                vis[i][j] = true;
                while (!q.isEmpty()) {
                    int[] idx = q.poll();
                    int x = idx[0];
                    int y = idx[1];

                    int[][] dir = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

                    for (int[] d : dir) {
                        int nx = x + d[0];
                        int ny = y + d[1];

                        if (nx >= 0 && ny >= 0 && nx < n && ny < m && land[nx][ny] == 1 && !vis[nx][ny]){

                            vis[nx][ny] = true;
                            q.add(new int[] { nx, ny });

                            maxRow = Math.max(maxRow, nx);
                            maxCol = Math.max(maxCol, ny);
                        }
                    }

                }
                ans.add(new int[]{i, j, maxRow, maxCol});
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}