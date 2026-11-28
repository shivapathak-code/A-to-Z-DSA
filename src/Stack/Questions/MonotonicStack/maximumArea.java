package Stack.Questions.MonotonicStack;

import java.util.ArrayDeque;
import java.util.Deque;

public class maximumArea {

    public static void findnextSmallerindex(int arr[] , int next[])
    {
        Deque<Integer> st = new ArrayDeque<>();
        int n = arr.length;

        // isme move kerte hain left to right;

        for(int i = arr.length-1;i>=0;i--){
            int currIndex = i;

            while(!st.isEmpty() && arr[st.peek()] >= arr[currIndex])
            {
                st.pop();
            }
            if(st.isEmpty())
            {
                next[i] = n;
            }
            else
            {
                next[i] = st.peek();
            }
            st.push(currIndex);
        }
    }
    public static void findprevSmallerindex(int arr[] , int prev[])
    {
        Deque<Integer> st = new ArrayDeque<>();

        // isme move kerte hain left to right;

        for(int i = 0;i<arr.length;i++){
            int currIndex = i;

            while(!st.isEmpty() && arr[st.peek()] >= arr[currIndex])
            {
                st.pop();
            }
            if(st.isEmpty())
            {
                prev[i] = -1;
            }
            else
            {
                prev[i] = st.peek();
            }
            st.push(currIndex);
        }
    }
    public int largestRectangleArea(int[] heights) {
        int prev[] = new int[heights.length];
        int next[] = new int[heights.length];

        findprevSmallerindex(heights , prev);
        findnextSmallerindex(heights , next);

        int maxArea = -1;

        for(int i = 0;i<heights.length;i++)
        {
            int height = heights[i];
            int width = next[i] - prev[i] -1;
            int area = height*width;

            maxArea = Math.max(maxArea , area);
        }

        return maxArea;


    }
    public int maximalAreaOfSubMatrixOfAll1(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int[] heights = new int[cols];
        int maxArea = -1;

        for(int i = 0;i<rows;i++)
        {
            for (int j = 0;j<cols;j++)
            {
                if(matrix[i][j] == 1)
                {
                    heights[j]++;
                }
                else
                {
                    heights[j] = 0;
                }
            }
            int area = largestRectangleArea(heights);
            maxArea = Math.max(maxArea , area);
        }
        return maxArea;
    }
}
