def solution(answers):
    answer = []
    
    patterns = [
        [1, 2, 3, 4, 5],
        [2, 1, 2, 3, 2, 4, 2, 5],
        [3, 3, 1, 1, 2, 2, 4, 4, 5, 5]
    ]
    score = [0, 0, 0]
    for i, a in enumerate(answers):
        for p in range(len(patterns)):
            if patterns[p][i%len(patterns[p])] == a:
                score[p] +=1
    
    max_score = max(score)
    
    return [p+1 for p in range(len(score)) if score[p] == max_score]