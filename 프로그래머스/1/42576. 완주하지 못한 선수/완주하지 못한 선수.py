from collections import Counter
def solution(participant, completion):
    
    result = Counter(participant) - Counter(completion)
    print(list(result.keys())[0])
    return list(result.keys())[0]