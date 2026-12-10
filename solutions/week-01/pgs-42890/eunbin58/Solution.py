#먼저 set으로 후보키인지 아닌지 판단 그리고 후보키가 나온다면 그건 제외하고 다음에 2씩 합쳐보기 그다음에는 3씩 합쳐보기 이런식으로 진행
#거의 총3~4시간 쓴것같네... 자꾸 될것 같은데 안되서 ai 힘 빌림
def solution(relation):
    N = len(relation[0])
    candidateKeys = []

    def dfs(cur, depth, goal, sumc):

        # 1. 최소성 검사 (가지치기)
        for key in candidateKeys:
            if key.issubset(sumc):
                return

        # 2. 목표 개수만큼 컬럼을 선택한 경우
        if depth == goal:
            s = set()

            # 3. 유일성 검사
            for row in relation:
                temp = []

                for col in sumc:
                    temp.append(row[col])

                s.add(tuple(temp))

            # 중복되는 행이 없다면 후보키 저장
            if len(s) == len(relation):
                candidateKeys.append(set(sumc))

            return

        # 4. 컬럼 조합 생성
        for i in range(cur, N):
            sumc.append(i)

            dfs(i+1, depth+1, goal, sumc)

            sumc.pop()

    # 5. 컬럼 1개부터 N개까지 탐색
    for goal in range(1, N+1):
        dfs(0, 0, goal, [])

    return len(candidateKeys)