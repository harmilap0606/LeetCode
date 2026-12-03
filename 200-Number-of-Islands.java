class Solution {
    static class Pair{
        int first;
        int second;

        Pair(int f, int s){
            this.first = f;
            this.second = s;
        }
    }

    static void bfs(int ro , int co , int[][] vis , char[][] grid){
        Queue<Pair> q = new LinkedList<Pair>();

        int n = grid.length;
        int m = grid[0].length;

        q.add(new Pair(ro,co));


        while(!q.isEmpty()) {
            int f = q.peek().first;
            int s = q.peek().second;

            q.remove() ;

            int[] dRow = {-1, 1, 0, 0};
int[] dCol = {0, 0, -1, 1};

for (int i = 0; i < 4; i++) {
    int nrow = f + dRow[i];
    int ncol = s + dCol[i];
    if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && vis[nrow][ncol] == 0 && grid[nrow][ncol] == '1') {
        vis[nrow][ncol] = 1;
        q.add(new Pair(nrow, ncol));
    }
}
        }
    }


    public int numIslands(char[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        int[][] vis = new int[n][m];

        int cnt = 0;

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){

                if(grid[i][j]=='1' && vis[i][j]==0){
                    cnt++;
                    bfs(i,j,vis,grid);
                }
            }
        }

        return cnt;
        
    }
}