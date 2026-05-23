public class Main {
    public static void main(String[] args){
        System.out.println("-------cycle detection in graphs-----");

        //undirected grap triangle
        Graph g1 = new Graph(4, false);
        g1.addEdge(0,1);
        g1.addEdge(1,2);
        g1.addEdge(2,0);
        g1.addEdge(0,3);
        printResult("Undirected triangle 0-1-2", g1);
         //tree
        Graph g2 = new Graph(5, false);
        g2.addEdge(0,1);
        g2.addEdge(1,2);
        g2.addEdge(2,3);
        g2.addEdge(3,4);
        printResult("Undirected - tree", g2);

        //disconected graph
        Graph g3 = new Graph(6, false);
        g3.addEdge(0,1);
        g3.addEdge(2,3);
        g3.addEdge(3,4);
        g3.addEdge(4,2);
        printResult("undirected - disconected", g3);

        //directed
        Graph g4 = new Graph(3, true);
        g4.addEdge(0,1);
        g4.addEdge(1,2);
        g4.addEdge(2,0);
        printResult("directed - simple cycle", g4);

        // directed no cycle
        Graph g5 = new Graph(4, true);
        g5.addEdge(0, 1);
        g5.addEdge(0, 2);
        g5.addEdge(1, 3);
        g5.addEdge(2, 3);
        printResult("Directed — DAG ", g5);

        // directed self-loop
        Graph g6 = new Graph(3, true);
        g6.addEdge(0, 1);
        g6.addEdge(1, 1);
        g6.addEdge(1, 2);
        printResult("Directed — Self-loop on vertex 1", g6);

        Graph g7 = new Graph(4, true);
        g7.addEdge(0, 1);
        g7.addEdge(1, 2);
        g7.addEdge(2, 3);
        g7.addEdge(3, 1);
        printResult("Directed — Back edge 3->1, cycle 1->2->3->1", g7);

    }
    private static void printResult(String label, Graph g) {
        boolean cycle = g.hasCycle();
        System.out.println("  " + label);
        System.out.println(g);
        System.out.println(cycle ? "  Cycle detected." : "  No cycle (acyclic).");
        System.out.println();
    }
}
