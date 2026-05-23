import java.util.*;
//
public class Graph {
    private final int vertices;
    private final List<List<Integer>> adjList;
    private final boolean directed;
    //makes graph with given numb of vertices
    public Graph(int vertices, boolean directed){
        this.vertices = vertices;
        this.directed = directed;
        adjList = new ArrayList<>();
        for (int i = 0; i< vertices; i++){
            adjList.add (new ArrayList<>());
        }
    }
    //adds edge between vertices, for undirected adds edge in both directions
    public void addEdge(int u, int v){
        adjList.get(u).add(v);
        if(!directed){
            adjList.get(v).add(u);
        }
    }

    //detects cycle
    public boolean hasCycle(){
        boolean[] visited = new boolean[vertices];
        if (directed){
            boolean[] recStack = new boolean[vertices];
            for (int i = 0; i< vertices; i++){
                if (!visited[i]){
                    if(dfsDirected(i, visited, recStack)){
                        return true;
                    }
                }
            }
        } else {
            for(int i=0; i<vertices; i++){
                if(!visited[i]){
                    if(dfsUndirected(i, -1, visited)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    // undirected graf (dfs)
    private boolean dfsUndirected (int node, int parent, boolean[] visited){
        visited[node]=true;
        for (int neighbor : adjList.get(node)){
            if (!visited[neighbor]){
                if(dfsUndirected(neighbor, node, visited)){
                    return true;
                }
            } else if (neighbor !=parent){
                return true;
            }
        }
        return false;
    }

    //directed graph (dfs+recursion)
    private boolean dfsDirected(int node, boolean[] visited, boolean[] recStack){
        visited[node]=true;
        recStack[node]=true;
        for (int neighbor : adjList.get(node)){
            if(!visited[neighbor]){
                if(dfsDirected(neighbor, visited, recStack)){
                    return true;
                }
            }else if(recStack[neighbor]){
                return true;
            }
        }
        recStack[node]=false;
        return false;
    }

    //utility
    public int getVertices(){return  vertices;}
    public boolean isDirected(){return directed;}
    public List<List<Integer>> getAdjList(){
        return Collections.unmodifiableList(adjList);
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(directed ? "Directed" : "Undirected")
                .append(" Graph (").append(vertices).append(" vertices)\n");
        for (int i = 0; i < vertices; i++) {
            sb.append(" ").append(i).append("->").append(adjList.get(i)).append("\n");
        }
        return sb.toString();
    }

}
