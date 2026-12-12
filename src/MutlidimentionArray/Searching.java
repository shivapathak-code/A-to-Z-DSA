package MutlidimentionArray;

import java.util.Scanner;

public class Searching {
        public static void main(String[] args)
        {
            Scanner sc = new Scanner(System.in);

            int rows = sc.nextInt();
            int colm = sc.nextInt();
            int ele = sc.nextInt();
            int[][] ans = new int[rows][colm];

            for(int i = 0;i<rows;i++)
            {
                for(int j = 0;j<colm;j++)
                {
                    ans[i][j] = sc.nextInt();
                }
            }

            for(int i = 0;i<rows;i++)
            {
                for(int j = 0;j<colm;j++)
                {
                    if(ans[i][j] == ele)
                    {
                        System.out.print(i + " " + j);
                        break;
                    }
                }
                System.out.println();
            }
        }
    }



