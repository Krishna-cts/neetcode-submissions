class Solution {
    public int numIslands(char[][] grid) {
        int noOfIslands=0;
        int[][] DIRS =new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){                
                if(grid[i][j]=='1'){   
                    dfs(grid,i,j,DIRS);
                    noOfIslands++;
                }
            }
        }
        return noOfIslands;
    }
    void dfs(char[][] grid,int i,int j,int[][] DIRS){
        grid[i][j]='0';
        for(int[] dir:DIRS){
            int ni=dir[0]+i;
            int nj=dir[1]+j;            if(ni<0||nj<0||ni==grid.length||nj==grid[0].length||grid[ni][nj]=='0') continue;

            dfs(grid,ni,nj,DIRS);
        }
    }
}
