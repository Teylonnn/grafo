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

    @Override
    public Integer depthFirstSearch(Vertex vertex, Map<Vertex, Boolean> visitedVertices, Integer soughtValue) {
        /*
           <- Algoritmo da busca em profundidade ->
            1 - Escolher um vértice aleatório do grafo;
            2 - Adicionar vértice inicial na tabela hash;
            3 - Verificar se o valor do vértice inicial é igual ao valor procurando, devolvendo o valor caso verdade;
            4 - Iterar sobre os vértices adjacentes;
            5 - Verificar se o vértice adjacente já foi visitado; Se sim, salta iteração;
            6 - Verificar se o valor procurado e igual ao valor do vértice adjacente; Se sim, devolve o valor;
            7 - Criar uma várivel auxiliar que irá receber da chamada recursiva;
            8 - Verificar se o retorno da função é válido, retorne o valor caso verdade;
            9 - Nada encontrado, devolve nulo;
        */

        // Demarcar o vértical inicial como visitado na tabela hash para evitar ficar preso em ciclos;
        visitedVertices.put(vertex, true);

        // Verificação sobre o vértice inicial para aferir se o valor bate com o procurado. Se sim, devolve o valor do vértice;
        if(vertex.getValorVertice() == soughtValue){
            return vertex.getValorVertice();
        }

        // Loop principal que itera sobre os vértices adjacentes do vértice atual;
        // Passos:
        // 1 - Averiguar se o vértice adjacente já foi visitado. Se sim, salta a iteração;
        // 2 - Averiguar se o valor do vértice adjacente é igual ao procurado. Se sim, devolve o valor;
        // 3 - Usar uma var auxiliar que recebe o retorno da chamada recursiva;
        // 4 - Se o retorno for válido, devolve o valor. Caso contrário, itera até não ter mais vértices a visitar;
        // 5 - Caso não encontrado, devolve nulo;
        for(int i = 0; i < vertex.getAdjacentVertices().size(); i++){
            if((visitedVertices.get(vertex.getAdjacentVertices().get(i))) != null){
                continue;
            }

            if(vertex.getAdjacentVertices().get(i).getValorVertice() == soughtValue){
                return vertex.getAdjacentVertices().get(i).getValorVertice();
            }

            Integer auxSoughtValue = depthFirstSearch(vertex.getAdjacentVertices().get(i), visitedVertices, soughtValue);

            if(auxSoughtValue != null){
                return auxSoughtValue;
            }
        }

        return null;
    }

    @Override
    public Integer depthFirstSearch(Vertex vertex, Integer soughtValue) {
        return depthFirstSearch(vertex, new HashMap<>(),soughtValue );
    }

    @Override
    public Integer breadFirstSearch(Vertex vertex, Integer soughtValue) {
        /*
            <- Algoritmo da busca em largura ->
            1 - Escolher um vértice aleatório do grafo;
            2 - Demarcar o vértice inicial na tabela hash e pôr na fila;
            3 - Iterar sobre os vértices da fila;
            4 - Remover o 1º valor da fila e mandar para uma var auxiliar;
            5 - Verificar se o valor da var auxiliar é igual ao procurado. Se sim, devolve o valor procurado;
            6 - Caso contrário, iterar sobre os vértices adjacentes;
            7 - Marcar o vértice adjacente como visitado e pôr na fila;
            8 - Caso não encontrado, devolver nulo;
        */

        // Criação da tabela hash para gerenciar vértices já visitados junto com uma fila que organiza os vértices que ainda serão visitados;
        Map<Vertex, Boolean> visitedVertices = new HashMap<>();
        Queue<Vertex> vertexToVisit = new LinkedList<>();

        // Demarcação inicial do vértice na tabela hash junto com adição na fila;
        visitedVertices.put(vertex, true);
        vertexToVisit.add(vertex);

        // Loop principal que itera sobre vértices que estão dentro da fila;
        // Passos:
        // 1 - Remove um vértice da fila e fazer ser o atual;
        // 2 - Verificar se o valor do vértice atual bate com o procurado. Se sim, devolve o valor;
        // 3 - Iterar sobre os vértices adjacentes do vértice atual;
        // 4 - Se o vértice já foi visitado, salta iteração;
        // 5 - Caso contrário, adiciona-o a tabela hash e manda para dentro da fila;
        while(vertexToVisit.peek() != null){
            Vertex currentVertex = vertexToVisit.remove();

            if(currentVertex.getValorVertice() == soughtValue){
                return currentVertex.getValorVertice();
            }

            for(Vertex adjacentVertex : currentVertex.getAdjacentVertices()){
                if(visitedVertices.get(adjacentVertex) == null){
                    visitedVertices.put(adjacentVertex, true);
                    vertexToVisit.add(adjacentVertex);
                }
            }
        }

        return null;
    }
}
