import java.io.*;
import java.util.*;

/* 
모든 가중치는 양수라 최적 경로는 사이클이 없으므로 X의 상한 내에서 DP를 돌리면 됨
dp[u][x]는 누적 X합이 x일 때 u번 정점에 도착했을 때의 최소 Y합
2차원 인접배열을 이용해서 x가 작은 순서대로 최솟값을 갱신하면 됨
도달 경로 없으면 -1 출력
*/




class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());

        for (int tc = 1; tc <= T; tc++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            // u번에서 next번으로 가는 길의 X, Y 가중치 저장
            // 0이면 길이 없다는 뜻
            int[][] edgeX = new int[N + 1][N + 1];
            int[][] edgeY = new int[N + 1][N + 1];

            for (int i = 0; i < M; i++) {
                st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken());
                int b = Integer.parseInt(st.nextToken());
                int x = Integer.parseInt(st.nextToken());
                int y = Integer.parseInt(st.nextToken());

                // 양방향 길이므로 양쪽 모두 저장
                edgeX[a][b] = x;
                edgeX[b][a] = x;
                edgeY[a][b] = y;
                edgeY[b][a] = y;
            }
            // 같은 정점 두 번 방문할 필요가 없으므로 -1
            // 문제에서 x 가중치가 9로 제한이니까 *9로 제한
            int maxX = (N - 1) * 9;
            int[][] dp = new int[N + 1][maxX + 1];

            // dp 배열 무한대로 초기화
            for (int i = 1; i <= N; i++) {
                Arrays.fill(dp[i], Integer.MAX_VALUE);
            }

            // 시작점: 1번 정점, X합 = 0, Y합 = 0
            dp[1][0] = 0;

            // X합이 작은 순서대로 탐색
            for (int x = 0; x <= maxX; x++) {
                for (int u = 1; u <= N; u++) {
                    // 아직 도착한 적 없는 상태는 건너뛰기
                    if (dp[u][x] == Integer.MAX_VALUE) continue;

                    // u번 정점에서 연결된 모든 다음 정점(next) 확인
                    for (int next = 1; next <= N; next++) {
                        if (edgeX[u][next] == 0) continue; // 연결된 길이 없으면 패스

                        int nextX = x + edgeX[u][next];
                        int nextY = dp[u][x] + edgeY[u][next];

                        if (nextX <= maxX && nextY < dp[next][nextX]) {
                            dp[next][nextX] = nextY;
                        }
                    }
                }
            }

            // 2번 정점의 최솟값 찾기
            int ans = Integer.MAX_VALUE;
            for (int x = 1; x <= maxX; x++) {
                if (dp[2][x] != Integer.MAX_VALUE) {
                    ans = Math.min(ans, x * dp[2][x]);
                }
            }

            // 2번 정점에 갈 수 있는 길이 없다면 -1
            if (ans == Integer.MAX_VALUE) {
                ans = -1;
            }

            System.out.println("#" + tc + " " + ans);
        }
    }
}