import java.io.*;
import java.util.*;

class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static int N;
    static int[][] cost;
    static int[] ar;
    static boolean[] visit;
    static int answer;

    public static void main(String[] args) throws IOException {
        N = Integer.parseInt(br.readLine().trim()); //아오 ㅋㅋ 누가 입력을 이렇게 공백 포함해서 받습니까 얘때문에 시간 날렸네
        cost = new int[N][N];
        ar = new int[N];
        visit = new boolean[N];
        answer = Integer.MAX_VALUE;

        for(int i = 0; i<N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for(int j = 0; j<N; j++)
                cost[i][j] = Integer.parseInt(st.nextToken());
        }

        //첫번째 장소에서 항상 시작하므로 방문처리
        visit[0] = true;
        dfs(0, 0, 0);
        System.out.println(answer);
    }

    //depth는 단순히 장소 선택 개수라고 보면 될듯
    //idx는 현재 장소를 뜻하는 변수
    static void dfs(int depth, int total, int idx) {
        //가지치기 : 특정 시점에서 합이 이전에 구한 합보다 크면 더이상 그 분기를 볼 필요 없음
        if (total > answer)
            return;
            
        //모든 장소를 다 방문했을 때 마지막 장소에서 첫번째 장소로 다시 돌아갈 수 있어야 함
        if (depth == N - 1) {
            if (cost[idx][0] != 0)
                answer = Math.min(total + cost[idx][0], answer);
            return;
        }

        //방문 아직 안한 장소이면서 현재 위치에서 이동 가능한 장소(cost가 0이 아니어야)라면 이동하고 cost더해줌
        for(int i = 0; i<N; i++) {
            if (!visit[i] && cost[idx][i] > 0) {
                visit[i] = true;
                dfs(depth + 1, cost[idx][i] + total, i);
                visit[i] = false;
            }
        }
    }
}