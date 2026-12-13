package MutlidimentionArray;

import java.util.Scanner;

public class daigonalsum {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int colm = sc.nextInt();
        int[][] ans = new int[rows][colm];

        for(int i = 0;i<rows;i++)
        {
            for(int j = 0;j<colm;j++)
            {
                ans[i][j] = sc.nextInt();
            }
        }

        int diagonalSum = 0;
        for(int i = 0;i<rows;i++)
        {
            for(int j = 0;j<colm;j++)
            {
                if(i == j)
                {
                    diagonalSum+=ans[i][j];
                }
            }

        }
        System.out.println(diagonalSum);
    }
}
