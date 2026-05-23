### Cycle detection in a graph
Using DFS we detect weather the graph has a cycle 

### how it works
![img.png](img.png) - creates adjacency list(false for undirected, true for directed)

![img_1.png](img_1.png)-  adds a directed edge u-> v, for undirected adds v->u

![img_2.png](img_2.png)- loops over all vertices and calls dfs

### Undirected 
![img_3.png](img_3.png)
- every edge goes to both directions so we track the parent so that we dont treat the retun edge as a cycle.

### Directed
![img_4.png](img_4.png)
- because parent tracing isnt enough a recursion stack traks the active dfs path, cycle exist when we reach a node still on that path

### Test cases 
1. undirected -> triagle -> cycle
2. undirected -> linear chain -> no cycle 
3. undirected -> disconected -> cycle
4. directed -> 0-1-2-0 -> cycle
5. directed -> dag -> no cycle
6. directed -> self loop v1 -> cycle 
7. directed -> back edge 3-1 -> cycle 

### Complexity 
TIME: O(V+E)
SPACE: O(V)

