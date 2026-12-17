from itertools import permutations

def solution(k, dungeons):
    best = 0
    
    for dungeon in permutations(dungeons):
        left = k
        cnt = 0
        for need, cost in dungeon:
            if need > left:
                break
            cnt+=1
            left-=cost
        best = max(best,cnt)
    
    return best