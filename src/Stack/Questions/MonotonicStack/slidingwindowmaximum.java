package Stack.Questions.MonotonicStack;

import java.util.Deque;
import java.util.LinkedList;

public class slidingwindowmaximum {

        public int[] maxSlidingWindow(int[] arr, int k) {
            int n = arr.length;

            int[] ans = new int[n - k + 1];
            Deque<Integer> dq = new LinkedList<>();

            int idx = 0;

            for (int i = 0; i < n; i++) {

                // Remove indices outside the current window
                while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                    dq.pollFirst();
                }

                // Remove smaller elements from the back
                while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[i]) {
                    dq.pollLast();
                }

                // Add current index
                dq.offerLast(i);

                // Store maximum for each complete window
                if (i >= k - 1) {
                    ans[idx++] = arr[dq.peekFirst()];
                }
            }

            return ans;
        }
    }

