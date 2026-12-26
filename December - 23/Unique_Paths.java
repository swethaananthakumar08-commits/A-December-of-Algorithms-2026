import java.util.*;
public class Unique_Paths {
    static int[] dr = {-1,1,0,0};
    static int[] dc = {0,0,-1,1};
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();
        int[][] grid=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                grid[i][j]=sc.nextInt();
            }
        }
        int ans=unique(grid,m,n);
        System.out.println(ans);
        sc.close();
    }
    static int unique(int[][] grid,int m,int n){
        boolean[][] visit=new boolean[m][n];
        int rem=0;
        int row=-1;
        int col=-1;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]!=-1){
                    rem++;
                }
                if(grid[i][j]==1){
                    row=i;
                    col=j;
                }
            }
        }
        return dfs(row,col,rem,grid,visit);
    }
    static int dfs(int row,int col,int rem,int[][] grid,boolean[][] visit){
        if(grid[row][col]==2){
            return (rem==1)?1:0;
        }
        int ans=0;
        visit[row][col]=true;
        rem--;
        for(int d=0;d<4;d++){
            int r=row+dr[d];
            int c=col+dc[d];
            if(r>=0 && c>=0 && r<grid.length && c<grid[0].length && grid[r][c]!=-1 && !visit[r][c]){
                ans+=dfs(r,c,rem,grid,visit);
            }
        }
        visit[row][col]=false;
        return ans;
    }
    
}
