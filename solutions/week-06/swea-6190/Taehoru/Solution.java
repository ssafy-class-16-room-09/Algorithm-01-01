import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine().trim());

        for (int tc = 1; tc <= T; tc++) {
            int N = Integer.parseInt(br.readLine().trim());
            int[] arr = new int[N];

            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < N; i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }
			
            // 단조 증가하는 수가 없을 때를 대비해 -1로 초기화
            int max = -1; 			

            // 1. 모든 쌍에 대해 완탐
            for (int i = 0; i < N - 1; i++) {
                for (int j = i + 1; j < N; j++) {
                    int product = arr[i] * arr[j];

                    // 2. 가지치기: 기존 최댓값보다 작거나 같으면 판별 생략
                    if (product <= max) {
                        continue;
                    }

                    // 3. 단조 증가하는 수인지 판별 후 최댓값 갱신
                    if (isMonotoneIncreasing(product)) {
                        max = product;
                    }
                }
            }

            sb.append("#").append(tc).append(" ").append(max).append("\n");
        }

        System.out.print(sb);
    }

    // 1의 자리부터 왼쪽 자릿수로 이동하며 단조 증가 여부 확인
    public static boolean isMonotoneIncreasing(int num) {
        
        // 한 자릿수 최댓값보다 큰 값으로 시작 (ex. 0~9보다 큰)
        int prevDigit = 10;

        while (num > 0) {
            int currDigit = num % 10;

            if (currDigit > prevDigit) {
                return false;
            }
            
            prevDigit = currDigit;
            num /= 10;
        }

        return true;
    }
}