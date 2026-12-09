#sort해서 낮은 순서대로 묶어서 넣는건? 그렇게 하면 몸무게가 낮은 사람부터 들어가니까 어짜피 그곳에서 자리가 안남는다면 뒤에 사람은 못타는 거잖아? 그럼 뒤에부터해도 똑같은거겠지?
#아 한번에 2명씩 밖에 못탄다는걸 못봄;;; 
#sum이 없어도 되는 문제였다. 어짜피 2명까지만 태우니까...

from collections import deque
def solution(people, limit):
    people.sort()
    q=deque(people)
    answer = 0
    sum=0
    while q:
        ad=q.pop()
        sum+=ad
        if(len(q)>0 and sum+q[0]<=limit):
            lp=q.popleft()
            sum+=lp
        sum=0
        answer+=1   
        
    return answer