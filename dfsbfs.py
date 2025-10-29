from collections import deque
graph = {
    0: [1, 2],
    1: [3, 4],
    2: [5],
    3: [],
    4: [],
    5: []
}


def dfs(node, visited=None):
    if visited is None:
        visited = set()
    if node in visited:
        return 
    print(node, end=' ')
    visited.add(node)
    for neighbor in graph.get(node, []):
        dfs(neighbor, visited)

def bfs(start):
    visited = set()
    queue = deque([start])
    visited.add(start)

    while queue:
        n = queue.popleft()
        print(n, end=" ")
        for neighbour in graph.get(n, []):
            if neighbour not in visited:
                visited.add(neighbour)
                queue.append(neighbour)                       

if __name__ == '__main__':
    dfs(0)
    print()
    bfs(0)
    print()