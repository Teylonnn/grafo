import model.Graph;
import model.Vertex;
import model.WeightedGraph;
import model.WeightedVertex;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

        System.out.println(" ");

        WeightedVertex atlanta = new WeightedVertex("Atlanta");
        WeightedVertex boston= new WeightedVertex("Boston");
        WeightedVertex chicago = new WeightedVertex("Chicago");
        WeightedVertex denver = new WeightedVertex("Denver");
        WeightedVertex elPaso = new WeightedVertex("El Paso");

        atlanta.addAdjacentVertex(boston, 100);
        atlanta.addAdjacentVertex(denver, 160);
        boston.addAdjacentVertex(chicago, 120);
        boston.addAdjacentVertex(denver, 180);
        chicago.addAdjacentVertex(elPaso, 80);
        denver.addAdjacentVertex(chicago, 40);
        denver.addAdjacentVertex(elPaso, 140);

        WeightedGraph grafoPonderado = new WeightedGraph();
        Map<String, Integer> tabelaDePrecoMaisBaratos = new HashMap<>();
        List<String> caminhoMaisCurto = new ArrayList<>();

        caminhoMaisCurto = grafoPonderado.dikAndShortestPath(atlanta, elPaso);

        System.out.println(caminhoMaisCurto);


        /*
        *   atlanta = City.new("Atlanta")
            boston = City.new("Boston")
            chicago = City.new("Chicago")
            denver = City.new("Denver")
            el_paso = City.new("El Paso")
            atlanta.add_route(boston, 100)
            atlanta.add_route(denver, 160)
            boston.add_route(chicago, 120)
            boston.add_route(denver, 180)
            chicago.add_route(el_paso, 80)
            denver.add_route(chicago, 40)
            denver.add_route(el_paso, 140)
        *
        * */

    }
}
