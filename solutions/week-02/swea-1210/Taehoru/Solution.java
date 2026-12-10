import java.io.*;
import java.util.*;

/*
단순 시뮬레이션 문제 (bfs로 풀려고 했는데 아직)
문제에 나온 대로 그대로 따라가는 방식으로 품
출발점 100개를 다 내려가 보는 대신 도착점 2에서 거꾸로 올라가고
옆에 1이 보이면 끝까지 옆으로 갔다가 다시 위로 올라가는 걸 반복
맨 윗줄에 도착했을 때 열 번호가 답
*/


class Solution {

    static final int N = 100;
    static int[][] map;

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        for (int t = 1; t <= 10; t++) {
            int num = Integer.parseInt(br.readLine().trim());

            map = new int[N][N];

            int goal = 0;

            for (int i = 0; i < N; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                for (int j = 0; j < N; j++) {
                    map[i][j] = Integer.parseInt(st.nextToken());
                    // 2를 찾으면 그 열을 기억해 둠
                    if (map[i][j] == 2) {
                        goal = j;
                    }
                }
            }
            // 도착점에서 거꾸로 올라가서 나온 출발점 출력
            System.out.println("#" + num + " " + climb(goal));
        }
    }

    // col에서 시작해 위로 올라가며 출발점의 열을 찾음
    public static int climb(int col) {
        // 맨 아랫줄에서 시작
        int row = N - 1;

        // 맨 윗줄(0)에 도착할 때까지 반복
        while (row > 0) {
            // 왼쪽이 1이면 가로선 -> 왼쪽으로 쭉 이동
            if (col > 0 && map[row][col - 1] == 1) {
                while (col > 0 && map[row][col - 1] == 1) {
                    col--;
                }
            }

            // 왼쪽이 아니고 오른쪽이 1이면 가로선 -> 오른쪽으로 쭉 이동
            else if (col < N - 1 && map[row][col + 1] == 1) {
                while (col < N - 1 && map[row][col + 1] == 1) {
                    col++;
                }
            }

            // 가로 이동이 끝났거나 가로선이 없으면 한 칸 위로
            row--;
        }

        // 맨 윗줄에 도착했을 때의 열
        return col;
    }
}