class Matrix
{
    int[][] arr;
    int m;
    int n;

    public Matrix(int[][] arr,int m,int n)
    {
        this.arr=arr;
        this.m=m;
        this.n=n;
    }

    public void display()
    {
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static Matrix multiply(Matrix A,Matrix B)
    {
        int[][] arr=new int[A.m][B.n];
        for(int i=0;i<A.m;i++)
        {
            for(int j=0;j<B.n;j++)
            {
                arr[i][j]=0;
                for(int k=0;k<A.n;k++)
                {
                    arr[i][j]=arr[i][j]+A.arr[i][k]*B.arr[k][j];
                }
            }
        }
        return new Matrix(arr,A.m,B.n);
    }
}

public class MatrixMultiplication
{
    public static void main(String[] args)
    {
        int m=2;
        int n=2;
        int p=2;
        int q=2;

        int[][] arrA={  {1,1},
                        {2,2}  };

        
        int[][] arrB={  {1,1},
                        {2,2}  };        

        Matrix A=new Matrix(arrA,m,n);
        Matrix B=new Matrix(arrB,p,q);

        Matrix C=Matrix.multiply(A,B);
        C.display();                        
    }
}