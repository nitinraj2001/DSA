// Online Java Compiler (Editor)
// Write and run Java online using this editor.

import java.util.*;
class Graph{
    int vertices;
    List<List<Integer>> adj;

    Graph(int vertices){
        this.vertices = vertices;
        adj = new ArrayList<>();
        for(int i=0; i<vertices; i++){
            adj.add(new ArrayList<>());
        }
    }

    public void addEdge(int vertexA, int vertexB){
        adj.get(vertexA).add(vertexB);
        // since the graph is undirected let's add edge in reverse also
        adj.get(vertexB).add(vertexA);
    }
}
class Main {
    public static void main(String[] args) {
        //System.out.println("Try clicking the Run button.");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of vertices in grp-> ");
        int vertices = sc.nextInt();
        // create a graph with given vertices
        Graph graph = new Graph(vertices);
        System.out.print("Enter number of edges in grp-> ");
        int edge = sc.nextInt();
        System.out.println("---Now enter the edges one by one----");
        for(int i = 0; i<edge; i++){
            int vertexA = 0, vertexB = 0;
            System.out.print("Enter " + i + " edge -> ");
            vertexA = sc.nextInt();
            vertexB = sc.nextInt();
            // now add the edge in the graph
            graph.addEdge(vertexA, vertexB);
            System.out.println();
        }

        System.out.println("Graph representation as below::");
        for(int i = 0; i<vertices; i++){
            System.out.println(i + " -> " + graph.adj.get(i));
        }
        
    }
}
