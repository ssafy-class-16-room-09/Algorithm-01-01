import java.util.*;

class Solution {
    public int solution(int[] A, int[] B) {
        int answer = 0;
        int idxA = 0, idxB = 0;
        int N = A.length;
        Arrays.sort(A);
        Arrays.sort(B);
        
        while (idxB < N) {
            //B가 이긴다면 정상 진행
            if (A[idxA] < B[idxB]) {
                answer++;
                idxA++;
                idxB++;
            } else {
                 // A[idxA] >= B[idxB]이면 A가 이기는데 이떄는 현재 B는 A의 최소값과 붙어도 지는거니까 누구랑 붙어도 짐. 그래서 B를 버리고 다음 B 점수로 이동
                idxB++;
            } 
        }
        return answer;
    }
}