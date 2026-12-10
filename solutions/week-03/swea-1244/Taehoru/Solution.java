import java.io.*;
import java.util.*;


// dfs + 백트래킹 + 가지치기
// 두 자리 숫자를 바꿔서 만들 수 있는 최댓값을 구하는 문제
// 같은 횟수에 같은 숫자를 이미 봤으면 더 볼 필요 없음
// DFS로 모든 경우를 탐색하면서 최댓값 갱신


class Solution {

    static char[] num;
    static int change;
    static int max;
    static boolean[][] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());

        for (int t = 1; t <= T; t++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            num = st.nextToken().toCharArray();
            change = Integer.parseInt(st.nextToken());

            max = 0;
            visited = new boolean[change + 1][1000000];

            dfs(0);
            System.out.println("#" + t + " " + max);
        }
    }

    public static void dfs(int depth) {
        int now = Integer.parseInt(new String(num));

        // 같은 횟수에 같은 숫자를 이미 봤으면 더 볼 필요 없음
        if (visited[depth][now]) {
            return;
        }
        visited[depth][now] = true;

        // 교환을 다 했으면 최댓값 갱신하고 끝
        if (depth == change) {
            max = Math.max(max, now);
            return;
        }

        // 두 자리 바꿔 보기
        for (int i = 0; i < num.length; i++) {
            for (int j = i + 1; j < num.length; j++) {
                swap(i, j);
                dfs(depth + 1);
                swap(i, j); 
            }
        }
    }

    // 자리 숫자 바꾸기
    public static void swap(int i, int j) {
        char tmp = num[i];
        num[i] = num[j];
        num[j] = tmp;
    }
}