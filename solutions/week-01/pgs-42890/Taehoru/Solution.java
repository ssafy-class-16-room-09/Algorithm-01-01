import java.util.*;

// 완탐하고 비트마스크
// 릴레이션의 컬럼 수가 최대 8개 -> 얼마 안됨
// 정확히는 2^8 - 1 = 255가지라함
// 그래서 완탐가능

// 1. 모든 조합을 생성하고 크기순으로 정렬함
// 2. 후보키로 확정된 조합이 현재 검사 중인 조합의 부분집합인지 확인
// 3. 최소성을 통과한 조합에 대해 해당 컬럼들의 값만 이어 붙임

class Solution {
    public int solution(String[][] relation) {
        int row = relation.length;
        int col = relation[0].length;

        // 1. 가능한 모든 컬럼 조합을 비트마스크 정수로 생성
        // 컬럼이 col개일 때, (1 << col)은 2의 col제곱을 의미함
        // 공집합(0)을 제외하기 위해 1부터 (1 << col) - 1까지 반복
        List<Integer> comb = new ArrayList<>();
        for (int i = 1; i < (1 << col); i++) {
            comb.add(i);
        }

        // 선택한 컬럼 개수가 적은 조합부터 검사하도록 오름차순 정렬
        // integer.bitCount(n): 정수 n을 이진수로 바꿨을 때 1의 개수(=선택된 컬럼 수)를 반환
        comb.sort((a, b) -> Integer.bitCount(a) - Integer.bitCount(b));

        // 후보키로 확정된 조합들을 저장할 리스트
        List<Integer> keys = new ArrayList<>();

        // 생성한 모든 컬럼 조합을 하나씩 꺼내어 검증
        for (int com : comb) {
            // 2.이미 찾은 후보키를 포함하고 있다면 후보키가 될 수 없으므로 패스
            if (!isMinimal(com, keys)) {
                continue;
            }

            // 3. 선택한 컬럼들만으로 모든 행을 유일하게 구분할 수 있다면 후보키에 추가
            if (isUnique(com, relation)) {
                keys.add(com);
            }
        }

        return keys.size();
    }

    // 최소성 메서드: 
    // 기존 후보키(key)가 현재 조합(comb)의 부분집합인지 확인
    private boolean isMinimal(int com, List<Integer> keys) {
        for (int key : keys) {
            // com와 key의 공통된 비트만 남겼을 때 key와 같다면
            // com이 key를 완전히 포함한다는 뜻
 
            if ((com & key) == key) {
                return false; // 최소성 위배
            }
        }
        return true; // 기존 어떤 후보키도 포함하지 않으므로 최소성 만족
    }

    // 유일성 검사 메서드: 현재 조합(com)에 해당하는 컬럼 값들을 합쳤을 때 중복 행이 없는지 확인
    public boolean isUnique(int com, String[][] relation) {
        int row = relation.length;
        int col = relation[0].length;
        
        Set<String> set = new HashSet<>();

        for (int r = 0; r < row; r++) {
            StringBuilder sb = new StringBuilder();
            
            // c번째 컬럼이 현재 조합(com)에 포함되어 있는지 비트 연산으로 확인
            for (int c = 0; c < col; c++) {
                if ((com & (1 << c)) != 0) {
                    sb.append(relation[r][c]).append(",");
                }
            }
            
            // 완성된 행의 식별 문자열을 Set에 추가
            set.add(sb.toString());
        }

        return set.size() == row;
    }
}