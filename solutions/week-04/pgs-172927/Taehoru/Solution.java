// 묶음마다 어떤 곡괭이를 쓸지 dfs로 전부 해 보는 완탐
// 곡괭이 3종류에 묶음 최대 10개라 3^10 정도밖에 안 돼서 가지치기 없이도 충분히 통과 가능
// 즉, 광물 최대 50개, 곡괭이 최대 10개라서 5개씩 묶으면 최대 10묶음 3^10 = 59049 정도라서 충분히 통과 가능함

// 광물 다 캤거나 곡괭이 다 떨어지면 최솟값 갱신
// 곡괭이 쓰고 돌아오면 다시 돌려놓는 백트래킹 빼먹지 않으면 됨

class Solution {
    
    // 헷갈리지 않기 위해 표 그대로 옮김
    // cost[곡괭이][광물] = 피로도
    static int[][] cost = {
        {1, 1, 1},
        {5, 1, 1},
        {25, 5, 1}
    };
    
    // 광물 이름을 번호로 바꾸기
    public static int type(String s) {
        if (s.equals("diamond")) {
            return 0;
        } else if (s.equals("iron")) {
            return 1;
        } else {
            return 2;
        }
    }
    
    static String[] mine;
    static int min;

    public int solution(int[] picks, String[] minerals) {
        mine = minerals;
        // 최솟값을 찾아야 하니까 아주 큰 값으로 시작
        min = Integer.MAX_VALUE;
        // 0번 광물부터, 피로도 0으로 dfs 시작
        dfs(picks, 0, 0);
        return min;
    }

    public static void dfs(int[] picks, int idx, int sum) {
        // 광물을 다 캤거나 곡괭이가 하나도 없으면 끝
        if (idx >= mine.length || picks[0] + picks[1] + picks[2] == 0) {
            min = Math.min(min, sum);
            return;
        }
        // 이번 묶음을 어떤 곡괭이로 캘지 3가지 다 해 보기
        for (int p = 0; p < 3; p++) {
            
            // 그 곡괭이가 남아 있을 때만
            if (picks[p] > 0) {
                
                // 곡괭이 하나 쓰기
                picks[p]--;
                
                // 남은 게 5개 미만이면 남은 만큼 피로도 계산
                int tired = 0;
                for (int k = idx; k < idx + 5 && k < mine.length; k++) {
                    tired += cost[p][type(mine[k])];
                }
                
                // 다음 캐러 가기
                dfs(picks, idx + 5, sum + tired);
                // 돌아오면서 곡괭이 다시 원복
                picks[p]++;
            }
            
        }
        
    }
    
}