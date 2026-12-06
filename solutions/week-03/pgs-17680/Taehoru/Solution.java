import java.util.*;
import java.io.*;

class Solution {
    public int solution(int cacheSize, String[] cities) {
        int answer = 0;
        
        // 앞쪽 오래된거 - 뒤쪽 최근꺼
        LinkedList<String> cache = new LinkedList<>();

        for (int i = 0; i < cities.length; i++) {
            // 대소문자 구분 안 하니까 소문자로 통일
            String city = cities[i].toLowerCase();

            // cache hit
            if (cache.remove(city)) {
                // 방금 썼으니까 맨 뒤로 다시 넣기
                cache.addLast(city);
                answer += 1;
            }
            // cache miss
            else {
                answer += 5;
                // 캐시 크기가 0이면 건너뜀
                if (cacheSize == 0) {
                    continue;
                }
                // 캐시가 꽉 찼으면 가장 오래된거 버리기
                if (cache.size() == cacheSize) {
                    cache.removeFirst();
                }
                // 새 도시를 맨 뒤에 넣기
                cache.addLast(city);
            }
        }
        return answer;
    }
}