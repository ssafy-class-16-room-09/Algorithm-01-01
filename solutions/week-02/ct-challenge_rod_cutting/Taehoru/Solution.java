import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] profit = new int[n];
        for (int i = 0; i < n; i++) {
            profit[i] = sc.nextInt();
        }
        // Please write your code here.

        int[] dp = new int[n+1];

        // 길이가 0이면 profit도 0
        dp[0] = 0;

        // 잘라낸 막대기 길이 j는 그냥 팔 때 수익은 profit[j - 1]
        // 남은 막대기 길이는 i-j 최대 수익은 dp[i - j]가 됨
        for (int i= 1; i <= n; i++) { 
            for (int j = 1; j <= i; j++) {
                int total = profit[j - 1] + dp[i - j];

                // 최댓값 갱신
                if (total > dp[i]) {
                    dp[i] = total;
                }
            }
        }
        System.out.println(dp[n]);
    }
}