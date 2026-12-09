from collections import deque

def solution(bridge_length, weight, truck_weights):
    answer = 0
    cur_weights = 0
    bridge = deque([0] * bridge_length)
    trucks = deque(truck_weights)
    
    while trucks or cur_weights > 0:
        answer+=1
        cur_weights -= bridge.popleft()
        if trucks and trucks[0] + cur_weights <= weight:
            truck = trucks.popleft()
            bridge.append(truck)
            cur_weights+=truck
        else:
            bridge.append(0)
    
    return answer