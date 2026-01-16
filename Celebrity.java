import java.util.*;
public class Celebrity{
    public static int celebrity(int mat[][]){
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<mat.length;i++){
            stack.push(i);
        }
        while(stack.size()>1){
            int col=stack.pop();
            int row=stack.pop();
            if(mat[row][col]==1)
                   stack.push(col);
            else
                   stack.push(row);
        }
        int x=stack.pop();
        for(int j=0;j<mat.length;j++){
            if(j==x)continue;
            if(mat[x][j]==1)
              return -1;
        }
        for(int i=0;i<mat.length;i++){
            if(i==x)continue;
            if(mat[i][x]==0)
               return -1;
        }
        return x;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int matrix[][]=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        int result=celebrity(matrix);
        if(result==-1){
            System.out.println("no celebrity");
        }
        else{
            System.out.println(result+" is the celebrity");
        }
    }
}