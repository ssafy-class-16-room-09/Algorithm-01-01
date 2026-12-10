class Solution {
    static String word = "ACFJMNRT";
    static boolean[] visited;
    static char[] line;
    static String[] cond; // data
    static int count; // 경우의 수 카운트

    public int solution(int n, String[] data) {
        visited = new boolean[8];
        line = new char[8];
        cond = data;
        count = 0;
       
        dfs(0);
        
        return count;
    }

    public static void dfs(int depth) {
        // 카운트
        if (depth == 8) {
            if (check()) {
                count++;    
            } return;
        }
        
        // dfs 돌기
        for (int i = 0; i < 8; i++) {
            if (!visited[i]) {
                visited[i] = true;
                line[depth] = word.charAt(i);
                dfs(depth + 1);
                visited[i] = false;
            }
        }
    }
    
    // 모든 조건을 만족하는지 하나씩 검사
    public static boolean check() {
        // 문자 배열을 문자열로 바꿔서 indexof로 위치를 쉽게 찾기
        String s = new String(line);
        
        // 일일이 다 찾아
        for (int i = 0; i < cond.length; i++) {
            // 첫 번째 글자: 조건을 낸 사람 -> 줄에서 몇 번째에 있는지
            int me = s.indexOf(cond[i].charAt(0));
            // 세번째 글자 : 상대방 -> 줄에서 몇 번째에 있는지
            int you = s.indexOf(cond[i].charAt(2));
            // 두 사람 사이에 있는 사람 수이고 바로 옆이면 0이라서 -1 나옴
            int gap = Math.abs(me - you) - 1;
            // 네 번째 글자: 비교 기호
            char op = cond[i].charAt(3);
            // 다섯 번째 글자: 문자 -> 정수로 바꾸기
            int num = cond[i].charAt(4) - '0';
            // 각각 기호별로 간격 비교
            if (op == '=' && gap != num) return false;
            if (op == '<' && gap >= num) return false;
            if (op == '>' && gap <= num) return false;
        }
        // 모든 조건 통과
        return true;
    }
}