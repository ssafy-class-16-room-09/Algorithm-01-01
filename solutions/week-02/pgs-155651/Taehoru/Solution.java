import java.util.*;
import java.io.*;
// t
// 제한 사항 작아서 완탐 (최대 100만 번)
// 시각 문자열 -> 분 단위 정수로 변환
// 입실 시각 기준 버블 정렬 (옆이랑 비교해서 앞이 늦으면 swap)
// 반복하면 일찍 오는 타임이 앞으로 옴
// 한 명씩 받으면서 방 배정
// rooms에는 방마다 다시 쓸 수 있는 시각 저장 (퇴실 + 청소 10분)
// 열어둔 방 중에 입실 시각 전에 비는 방 있으면 거기 넣고 시각 갱신
// found로 찾았는지 체크, 못 찾으면 새 방 추가
// rooms 크기 = 필요한 최소 객실 수

class Solution {
    
    // 하루를 분으로 바꾸면 24 * 60 = 1440
    // 해당 문자열 부분을 짤라서 정수 분(min)으로 변환함
    public static int toMinute(String time) {
        String[] parts = time.split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);
        return hour * 60 + minute;
    }
    
    public int solution(String[][] book_time) {
        int n = book_time.length; 

        // 모든 시간을 분 단위로 
        int[][] times = new int[n][2];
        for (int i = 0; i < n; i++) {
            // 입실 저장
            times[i][0] = toMinute(book_time[i][0]);
            // 퇴실 저장
            times[i][1] = toMinute(book_time[i][1]);
        }

        // 입실 시간 빠른 순서대로 정렬
        // 버블 정렬
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (times[j][0] > times[j + 1][0]) {
                    // 두 예약의 자리를 통째로 바꾸기
                    int[] temp = times[j];
                    times[j] = times[j + 1];
                    times[j + 1] = temp;
                }
            }
        }

        ArrayList<Integer> rooms = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            // 입실
            int start = times[i][0];
            // 퇴실
            int end = times[i][1];
            // 10분간 청소
            int clean_room = end + 10;

            boolean found = false; 

            // 지금까지 열린 방들 확인
            for (int r = 0; r < rooms.size(); r++) {
                if (rooms.get(r) <= start) {
                    rooms.set(r, clean_room);
                    found = true;
                    break;
                }
            }

            // 들어갈 수 있는 방 없다?
            // 새 방 추가
            if (!found) {
                rooms.add(clean_room);
            }
        }
        return rooms.size();
    }

}