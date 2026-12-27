class Solution {
    Set<int[]> visit= new HashSet<>();
    public static final int[][] directions={{0,1},{0,-1},{1,0},{-1,0}};
    public int numIslands(char[][] grid) {
        int r=grid.length, c=grid[0].length;
        int island=0;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(grid[i][j]=='1'){
                    bfs(i,j, grid);
                    island+=1;
                }
            }
        }
        return island;
    }
    public void bfs(int r, int c, char[][] grid){
        Queue<int[]> q= new LinkedList<>();
        q.add(new int[]{r,c});
        grid[r][c]='0';
        while(!q.isEmpty()){
            int[] node= q.poll();
            int row=node[0], col=node[1];
            for(int[] dir: directions){
                int nr=row+dir[0], nc=col+dir[1];
                if(nr>=0 && nc>=0 && nr<grid.length && nc< grid[0].length && grid[nr][nc]=='1'){
                    q.add(new int[]{nr,nc});
                    grid[nr][nc]='0';
                }
            }
        }
    }
}
