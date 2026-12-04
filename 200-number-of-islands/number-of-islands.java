class Solution {
    public void dfs(char[][] mat,boolean[][] visited,int r,int c,int m,int n){
        if(r < 0 || c < 0 || r >= m || c >= n || mat[r][c] == '0' || visited[r][c]){
            return;
        }
        visited[r][c] = true;

        dfs(mat,visited,r+1,c,m,n);
        dfs(mat,visited,r-1,c,m,n);
        dfs(mat,visited,r,c+1,m,n);
        dfs(mat,visited,r,c-1,m,n);

    }
    public int numIslands(char[][] grid) {
        int count = 0;
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == '1' && !visited[i][j]){
                    dfs(grid,visited,i,j,m,n);
                    count++;
                }
            }
        }
        return count;
    }
}