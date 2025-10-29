import heapq

def astar(graph, start, goal, heuristic):
    # Step 1: Initialization
    open_list = []
    heapq.heappush(open_list, (0, start))
    g = {start: 0}        # cost so far
    parent = {start: None}  # to reconstruct path

    # Step 2: Main loop
    while open_list:
        f, current = heapq.heappop(open_list)
        print(f"Visiting {current} with f={f}")  # debug line

        # Step 3: Check goal
        if current == goal:
            path = []
            while current:
                path.append(current)
                current = parent[current]
            return path[::-1]

        # Step 4: Explore neighbors
        for neighbor, cost in graph[current].items():
            new_g = g[current] + cost
            if neighbor not in g or new_g < g[neighbor]:
                g[neighbor] = new_g
                f = new_g + heuristic[neighbor]
                heapq.heappush(open_list, (f, neighbor))
                parent[neighbor] = current

    return None  # no path found


# ======= Example =======
graph = {
    'A': {'B': 1, 'C': 4},
    'B': {'C': 2, 'D': 5},
    'C': {'D': 1},
    'D': {}
}

heuristic = {
    'A': 7,
    'B': 6,
    'C': 2,
    'D': 0
}

if __name__ == "__main__":
    path = astar(graph, 'A', 'D', heuristic)
    print("Shortest Path:", path)
