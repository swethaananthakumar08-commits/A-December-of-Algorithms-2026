import java.util.*;
public class Crater_Fields {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        char[][] grid=new char[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                grid[i][j]=sc.next().charAt(0);
            }
        }
        boolean visit[][]=new boolean[r][c];
        int count=0;
        int max=0;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(grid[i][j]=='1' && !visit[i][j]){
                    count++;
                    max=Math.max(max,dfs(grid,visit,i,j));
                }
            }
        }
        System.out.println(count+" "+max);
        sc.close();
    }
    static int dfs(char[][] grid,boolean[][] visit,int r,int c){
        if(r<0||r>=grid.length||c<0 || c>=grid[0].length ||grid[r][c]=='0'|| visit[r][c]){
            return 0;
        }
        visit[r][c]=true;
        int m=1;
        m+=dfs(grid,visit,r-1,c);
        m+=dfs(grid,visit,r+1,c);
        m+=dfs(grid,visit,r,c-1);
        m+=dfs(grid,visit,r,c+1);
        return m;
    }
    
}
