#먼저 모든 순열을 다 구해야함
#이때 앞에가 0이 되는건 빼고, 그리고 중복도 빼고 set으로 만들자
#이 후에 해당 수가 소수인지 구하는 것을 작성

def solution(numbers):
    answer=0
    N=len(numbers)
    visited = [False]*N
    result=[]
    s=set()
    
    #모든 순열을 구해요
    def permutation():
        if result:
            count=''
            for j in result:
                count+=j
            #이때 만들어진 수의 첫 글자가 0이 아닐때만 set에 넣어요
            if (count[0]!='0'):
                s.add(int(count))
            
        for i in range(N):
            if visited[i]:
                continue
            
            visited [i] =True
            result.append(numbers[i])
            
            permutation()
            
            result.pop()
            visited[i]=False
            
            
    permutation()
    
    #set에 들어간 것들을 돌면서 소수인지 아닌지 찾아요
    result=0
    for j in s:
        if(j==1):
            continue
        for k in range(2,j):
            if(j%k==0):
                result+=1
                break;
        if(result==0):
            answer+=1
        result=0
    return answer