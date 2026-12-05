class Solution {
    static class Pair{
            int first;
            int second;
            Pair(int first , int second){
                this.first = first;
                this.second = second;
            }
        }

    static void bfs(int ro , int co , int[][] vis , char[][] grid){

        int n = grid.length;
int m = grid[0].length;

        vis[ro][co] = 1;

        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(ro,co));

           

            int[] dRow = {-1,0,1,0};
            int[] dCol = {0,1,0,-1};


        while(!q.isEmpty()){
            int row = q.peek().first;
            int col = q.peek().second;
            q.remove();

            for (int i = 0; i < 4; i++) {
                int nrow = row + dRow[i];
                int ncol = col + dCol[i];

                if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m
                        && vis[nrow][ncol] == 0 && grid[nrow][ncol] == '1') {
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

        int count = 0;

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){

                if(vis[i][j]==0 && grid[i][j]=='1'){
                    count++;
                    bfs(i,j,vis,grid);
                }

            }
        }

        return count;
        
    }
}