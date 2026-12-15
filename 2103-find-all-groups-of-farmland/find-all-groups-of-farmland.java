class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    
                    int mxr = i;
                    int mxc = j;

                    for(int k = i; k<m; k++){
                        if(land[k][j] != 1) break;
                        mxr = k;
                    }


                    for(int k = j; k<n; k++){
                        if(land[i][k] != 1) break;
                        mxc = k;
                    }

                    for(int k=i; k<=mxr; k++){
                        for(int l=j; l<=mxc; l++){
                            land[k][l] = 0;
                        }
                    }

                    ans.add(new int[]{i,j,mxr,mxc});
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}