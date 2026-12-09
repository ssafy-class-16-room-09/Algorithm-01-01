import java.util.*;

class Solution {
    int[] ar;   //K개의 유형에 배치되는 상담원 수
    int[][] global_reqs;
    int answer;
    int N, K;
    
    public int solution(int k, int n, int[][] reqs) {
        answer = Integer.MAX_VALUE;
        ar = new int[k];
        Arrays.fill(ar, 1); //유형별로 최소 1명은 있어야 해서 
        global_reqs = reqs;
        N = n;
        K = k;
        
        dfs(0, 0);
        
        return answer;
    }
    
    //유형별로 빼둔 1*K 명 제외하고 K개의 상담유형 중 N-K명을 중북을 허락하여 배치 (중복조합)
    void dfs(int depth, int start) {
        if (depth == N-K) { //N-K명 다 할당했으면 스케줄링
            int time = 0;
            
            //i+1은 현재 유형, ar[i]는 그 유형에 배치된 상담원 수
            for(int i = 0; i<K; i++)
                time += scheduling(i+1, ar[i]);
            
            answer = Math.min(time, answer);
            return;
        }
        
        //조합문제는 start를 사용하고 인자로 start=i+1인데 중복조합이면 자기자신을 다시
        //선택 가능하니까 start=i 넘겨줌
        for(int i = start; i < K; i++) {
            ar[i]++;
            dfs(depth + 1, i);
            ar[i]--;
        }
    }
    
    int scheduling(int kind, int size) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        int time = 0;
        
        //해당하는 유형인 경우 스케줄링 (문제에서 이미 시작시간 기준으로 정렬되어 있어서 정렬 필요 없음)
        //힙에 종료시간을 넣고 req의 시작 시간과 비교해서 req이 들어갈 수 있다면 넣고
        //아니면 대기시간을 더하고 넣어줌
        for(int[] req : global_reqs) {
            if (req[2] != kind)
                continue;
            
            int startTime = req[0];
            int endTime = req[0] + req[1];
            
            //바로 상담 가능할 때
            if (heap.size() == 0)
                heap.offer(endTime);
            else {
                //상담 끝난 사람이 있을때 (등호이면 바로 끝난 사람)
                if (startTime >= heap.peek()) {
                    heap.poll();
                    heap.offer(endTime);
                } else {
                    //다른 상담원에게 상담 가능할 때
                    if (heap.size() < size)
                        heap.offer(endTime);
                    else {
                        //상담원 다 찼고 대기해야 할 때
                        int wait = heap.poll() - startTime;
                        time += wait;
                        heap.offer(endTime + wait);
                    }
                }
            }
        }
        
        return time;
    }
}