class Solution2 {
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int maxArea = 0;
        boolean[][] vis = new boolean [n][m];
        for(int i = 0;i<n;i++){
           for (int j = 0;j<m;j++){
            if(grid[i][j] == 1 && !vis[i][j]){
                int area = dfs(i,j,n,m,grid,vis);
                 maxArea = Math.max(maxArea,area);
            }
           }
        }
        return maxArea;
    }
    private int dfs(int i,int j,int n,int m, int grid[][],boolean[][] vis){
        if(i<0||j<0||i>=n||j>=m||grid[i][j] == 0|| vis[i][j]){
            return 0;
        }
        vis[i][j] = true;
        int area =1;

        area+= dfs(i-1,j,n,m,grid,vis);
        area+= dfs(i+1,j,n,m,grid,vis);
        area+= dfs(i,j-1,n,m,grid,vis);
        area+= dfs(i,j+1,n,m,grid,vis);

        return area;

    }
}