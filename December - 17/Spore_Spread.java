import java.util.*;
public class Spore_Spread {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Queue<int[]> que=new LinkedList<>();
        int m=sc.nextInt();
        int n=sc.nextInt();
        int[][] grid=new int[m][n];
        int fresh=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                grid[i][j]=sc.nextInt();
                if(grid[i][j]==1){
                    fresh++;
                }
                else if(grid[i][j]==2){
                    que.offer(new int[]{i,j});
                }
            }
        }
        int min=0;
        int[] dr={-1,1,0,0};
        int[] dc={0,0,-1,1};
        while(!que.isEmpty() && fresh>0){
            int size=que.size();
            for(int i=0;i<size;i++){
                int[] curr=que.poll();
                int row=curr[0];
                int col=curr[1];
                for(int d=0;d<4;d++){
                    int r=row+dr[d];
                    int c=col+dc[d];
                    if(r>=0 && r<m && c>=0 && c<n && grid[r][c]==1){
                        grid[r][c]=2;
                        fresh--;
                        que.offer(new int[]{r,c});
                    }
                }

            }
            min++;
        }
        System.out.println(fresh==0?min:-1);
        sc.close();
    }
    
}
