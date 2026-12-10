class Solution {
    //최악의 경우 10^9분 걸리는 심사관이 10^9명을 모두 심사할 때 걸리는 시간
    //L을 가져가 (안가져가면 int*int라 오버플로우 남. 왜 계속 안나오나 했네 아마 둘중 하나만 해도 될듯? 큰 자료형으로 바뀌니까)
    final long MAX = 1000000000L * 1000000000L;
    
    public long solution(int n, int[] times) {
        long left = 0;
        long right = MAX;
        
        while (left < right) {
            long mid = (left + right) / 2;
            long count = 0;
            
            //현재 mid는 주어진 시간이고 그 동안 심사 가능한 인원을 구해줌
            for(int time : times) 
                count += (mid / time);
            
            //인원보다 많으면 mid보다 큰 시간들은 전부 다 가능하니까 더이상 볼 필요가 없음(mid가 이제 최대가 됨, mid도 가능하니 mid-1이 아니라 mid가 그대로 right로)
            //인원보다 작으면 mid보다 작은 시간들은 볼 필요 없고 mid+1부터 다시 봄 
            if (count >= n)
                right = mid;
            else
                left = mid + 1;
        }
        
        return left;
    }
}