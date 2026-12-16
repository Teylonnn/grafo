package model;

import repository.GraphRepository;
import repository.VertexRepository;

import java.util.*;

public class Graph implements GraphRepository {

    // Função que percorre todos os vértices de um grafo a partir de um vértice aleatório (grafo conectado,
    // usando de uma call stack para gerenciar as funções em andamento;
    // Eficiência: O(V + E);
    // Comportamento: Vertical em camadas;
    @Override
    public void depthFirstTraversal(Vertex vertex, Map<Vertex, Boolean> visitedVertices) {
         // Marca o vértice inicial como já visitado para evitar cair em ciclos;
         visitedVertices.put(vertex, true);
         // Exibição do dado no vértice atual;
         System.out.println(vertex.getValorVertice());
         // Loop principal da função que itera sobre os vértices adjacentes do atual, verificando se o vértice já foi visitado.
         // Caso visitado, salta iteração. Caso contrário, chama a função recursivamente passando o vértice
         // adjacente não visitado junto com a tabela hash;
         for(int i = 0; i < vertex.getAdjacentVertices().size(); i++){
             if((visitedVertices.get(vertex.getAdjacentVertices().get(i)) != null)){
                 continue;
             }

             depthFirstTraversal(vertex.getAdjacentVertices().get(i), visitedVertices);
         }
    }

    @Override
    public void depthFirstTraversal(Vertex vertex) {
         depthFirstTraversal(vertex, new HashMap<>());
    }

    // Função que percorre todos os vértices de um grafo a partir de um vértice aleatório (grafo conectado),
    // usando de uma pilha para gerenciar os vértices não visitados;
    // Eficiência: O(V + E);
    // Comportamento: Horizontal em espiral;
    @Override
    public void breadthFirstTraversal(Vertex vertex) {
        // Criar de uma tabela hash para gerenciar vértices já visitados e uma fila para gerenciar a visita
        // aos vértices não visitados ainda;
        Map<Vertex, Boolean> visitedVertices = new HashMap<>();
        Queue<Vertex> vertexToVisit = new LinkedList<>();

        // Demarcação inicial do vértice inicial na tabela hash e adição na fila de não visitados;
        visitedVertices.put(vertex, true);
        vertexToVisit.add(vertex);

        // Loop principal que irá iterar enquanto houver vértices na fila;
        // Passos:
        // 1 - Remove o 1º vértice e faz ser o vértice atual;
        // 2 - Exibe o dado do vértice atual;
        // 3 - Itera os vértices adjacentes do vértice atual;
        // 4 - Se o vértice adjacente já foi visitado, salta iteração;
        // 5 - Caso contrário, manda o vértice como já visitado e adiciona-o a fila;
        while(vertexToVisit.peek() != null){
            Vertex currentVertex = vertexToVisit.remove();

            System.out.println(currentVertex.getValorVertice());

            for(Vertex adjacentVertex : currentVertex.getAdjacentVertices()){
                if((visitedVertices.get(adjacentVertex) == null)){
                    visitedVertices.put(adjacentVertex, true);
                    vertexToVisit.add(adjacentVertex);
                }
            }
        }
    }

}
