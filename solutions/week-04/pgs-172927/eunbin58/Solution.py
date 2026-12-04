#곡갱이 하나 들어 하나씩 캐 => 무조건 5번은 캐야해 
#곡갱이가 없거나광물이 없으면 끝
#그러면 일단 광물을 5개씩 나누자 그리고 그 안에 각각 dia랑 iron이랑 stone이 몇개 있는지 세
#곡갱이 수만큼 *5개 만큼만 보면 돼
#그 후에 dia가 많은것부터 없애 그다음 iron쓰고 그다음 stome쓰면 되는거 아닐까?
def solution(picks, minerals):
    dia=picks[0]
    iron=picks[1]
    stone=picks[2]
    answer = 0
    
    #만약 곡갱이 수보다 광물이 많으면 광물 수를 곡갱이 수*5로 줄임
    if(len(minerals)>sum(picks)*5):
        minerals=minerals[:sum(picks)*5]
    
    
    diaCnt=0
    stoneCnt=0
    ironCnt=0
    cntList=[]
    
    #광물을 5개씩 나누고 그 안에 dia, iron, stone이 몇개 있는지 세서 cntList에 넣음
    #cntlist를 dia > iron > stone 순으로 정렬
    for i in range (1,len(minerals)+1):
        if(minerals[i-1]=="diamond"):
            diaCnt+=1
        elif(minerals[i-1]=="stone"):
            stoneCnt+=1
        else:
            ironCnt+=1
        if(i%5==0 or i==len(minerals)):
            cntList.append([diaCnt,ironCnt,stoneCnt])
            diaCnt=0
            stoneCnt=0
            ironCnt=0
    cntList.sort()

    
    #다이아 -> 철 > 돌 순으로 캐기
    for _ in range (dia):
        if(len(cntList)==0):
            break
        cur=cntList.pop()
        answer+=sum(cur)
    for _ in range (iron):
        if(len(cntList)==0):
            break
        cur=cntList.pop()
        answer+=cur[0]*5+cur[1]+cur[2]
    for _ in range (stone):
        if(len(cntList)==0):
            break
        cur=cntList.pop()
        answer+=cur[0]*25+cur[1]*5+cur[2]
    
    
    
    return answer