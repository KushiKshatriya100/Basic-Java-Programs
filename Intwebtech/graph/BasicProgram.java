package graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Node{
    String id;
    List<Edge> edges;
    public Node(String id){
        this.id = id;
        this.edges = new ArrayList<>();
    }
}
class Edge{
    Node destination;
    int weight;
    public Edge(Node destination, int weigth){
        this.destination = destination;
        this.weight = weight;
    }
}
class Graph {
    Map<String, Node> nodes;

    public Graph() {
        this.nodes = new HashMap<>();
    }

    public void addNode(String id) {
        nodes.put(id, new Node(id));
    }

    public void addEdge(String sourceId, String destinationId, int weight) {
        Node source = nodes.get(sourceId);
        Node destination = nodes.get(destinationId);
        source.edges.add(new Edge(destination, weight));
    }

    public void printGraph() {
        for (Node node : nodes.values()) {
            System.out.print(node.id + " -> ");
            for (Edge edge : node.edges) {
                System.out.print(edge.destination.id + " (weight: " + edge.weight + ") ");
            }
            System.out.println();
        }
    }
}

public class BasicProgram{
    public static void main(String args[]){
        System.out.println("Hello Bhai this is my First Graph Program");
    }
}
