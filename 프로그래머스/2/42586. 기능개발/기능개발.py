def solution(progresses, speeds):
    completed_day = []
    result = []
    for progress, speed in zip(progresses, speeds):
        day = (100 - progress + speed - 1) // speed
        completed_day.append(day)

    current = completed_day[0]
    cnt = 1

    for i in range(1, len(completed_day)):
        if completed_day[i] <= current:
            cnt += 1
        else:
            result.append(cnt)
            current = completed_day[i]
            cnt = 1
    result.append(cnt)

    return result