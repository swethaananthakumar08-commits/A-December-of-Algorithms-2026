import java.util.*;
public class Lunar_Mining_Colony {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        PriorityQueue<int[]> pq=new PriorityQueue<>(
            (a,b)-> Integer.compare(a[0], b[0])
        );
        int m=sc.nextInt();
        int n=sc.nextInt();
        int[][] pressure=new int[m][n];
        boolean[][] visit=new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                pressure[i][j]=sc.nextInt();
                if(i==0 ||i==m-1||j==0||j==n-1){
                    pq.offer(new int[]{pressure[i][j],i,j});
                    visit[i][j]=true;
                }
            }
        }
        int total=0;
        int[] dr={-1,1,0,0};
        int[] dc={0,0,-1,1};
        while(!pq.isEmpty()){
            int[] curr=pq.poll();
            int h=curr[0];
            int r=curr[1];
            int c=curr[2];
            for(int d=0;d<4;d++){
                int row=r+dr[d];
                int col=c+dc[d];
                if(row>0 && row<m-1 && col>0 && col<n-1 && !visit[row][col]){
                    total+=Math.max(0,h-pressure[row][col]);
                    visit[row][col]=true;
                    //store effective height in newly visited cell 
                    pq.offer(new int[]{Math.max(h,pressure[row][col]),row,col});
                }
            }
        }
        System.out.println(total);
        sc.close();
    }
}
