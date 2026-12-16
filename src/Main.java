import model.Graph;
import model.Vertex;

public class Main{
    public static void main(String[] args) {
        // Testes sintéticos sobre os métodos de busca em grafo.
        Vertex v1 = new Vertex(10);
        Vertex v2 = new Vertex(20);
        Vertex v3 = new Vertex(30);
        Vertex v4 = new Vertex(40);
        Vertex v5 = new Vertex(50);
        Vertex v6 = new Vertex(60);

        v1.addAdjacentVertex(v2);
        v1.addAdjacentVertex(v3);
        v2.addAdjacentVertex(v4);
        v2.addAdjacentVertex(v5);
        v3.addAdjacentVertex(v6);

        Graph graph = new Graph();
        // Execução de teste sintético inicial sobre pesquisa em profundidade;
        graph.depthFirstTraversal(v1);

        System.out.println(" ");
        // Execução de teste sintético inicial sobre pesquisa em largura;
        graph.breadthFirstTraversal(v1);

        System.out.println(" ");

        System.out.println(graph.depthFirstSearch(v1, 40));

        System.out.println(" ");

        System.out.println(graph.breadFirstSearch(v1, 40));

    }
}
