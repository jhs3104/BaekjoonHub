def solution(brown, yellow):
    answer = []
    total = brown+yellow
    
    for h in range(3,total):
        #total이 h로 나누어 떨어져야함
        if(total%h != 0):
            continue
        w = total//h
        if(w<h):
            continue
        if((w-2) * (h-2) == yellow):
            answer.append(w)
            answer.append(h)
            break
    
    return answer