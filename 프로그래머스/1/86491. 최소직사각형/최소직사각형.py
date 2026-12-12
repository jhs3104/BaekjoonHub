def solution(sizes):
    for size in sizes:
        size.sort(reverse=True)
        width = max(size[0] for size in sizes)
        height = max(size[1] for size in sizes)

    return width * height