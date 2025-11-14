import java.util.Scanner;

class Matrix
{
    public static void main(String[] args)
    {
        int m,n,p,q,i,j,k;
        System.out.println("Enter m and n: ");
        Scanner scan=new Scanner(System.in);
        m=scan.nextInt();
        n=scan.nextInt();
        System.out.println("Enter matrix A: ");
        int[][] A=new int[m][n];
        for(i=0;i<m;i++)
        {
            for(j=0;j<n;j++)
            {
                A[i][j]=scan.nextInt();
            }
        }
        System.out.println("Enter p and q: ");
        p=scan.nextInt();
        q=scan.nextInt();
        System.out.println("Enter matrix B: ");
        int[][] B=new int[p][q];
        for(i=0;i<p;i++)
        {
            for(j=0;j<q;j++)
            {
                B[i][j]=scan.nextInt();
            }
        }
        if(n!=p)
        {
            System.out.println("Matrix multiplication not possible");
        }
        else
        {
            int[][] C=new int[50][50];
            for(i=0;i<m;i++)
            {
                for(j=0;j<q;j++)
                {
                    C[i][j]=0;
                    for(k=0;k<n;k++)
                    {
                        C[i][j]=C[i][j]+A[i][k]*B[k][j];
                    }
                }
            }
            for(i=0;i<m;i++)
            {
                for(j=0;j<q;j++)
                {
                    System.out.print(C[i][j]+" ");
                }
            }
        }
    }
}