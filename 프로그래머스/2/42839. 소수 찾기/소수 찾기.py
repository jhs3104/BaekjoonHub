from itertools import permutations

def is_prime(num):
    if num < 2:
        return False
    
    for i in range(2, int(num**0.5)+1):
        if num % i == 0:
            return False
    return True

def solution(numbers):
    answer = 0
    nums = set()
    
    for r in range(1, len(numbers)+1):
        for p in permutations(numbers,r):
            nums.add(int("".join(p)))
    
    for num in nums:
        if is_prime(num):
            answer+=1
            
    return answer