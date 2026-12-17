package model;

import java.util.*;

public class WeightedGraph implements repository.WeightedGraphRespository {
    @Override
    public List<String> dikAndShortestPath(WeightedVertex initialVertex, WeightedVertex finalVertex) {
        /*
            <- Algoritmo de Dijkstra ->
                1 - Escolher um vértice aleatório e fazer ele ser o vértice atual;
                2 - Averiguar os vértices vizinhos e os seus respectivos pesos desse vértice atual;
                3 - Se o valor do vértice adjacent é menor que o está na tabela de preço barato ou não há nada registrado
                ,deve fazer:
                    a - Atualizar a tabela de preço mais barato;
                    b - Atualizar a tabela de ponto de parada anterior;
                4 - Escolher o vértice adjacente mais barato do vértice atual e fazer ele ser o vértice atual;
                5 - Replicar do 2º ao 4º passo até não ter mais vértices a visitar;

        */
        // <- Criação de váriaveis auxiliares ->
        Map<String, Integer> cheapestPricesTable = new HashMap<>(); // Tabela que armazena o menor custo entre dois vértices.
        Map<String, String> cheapestPricesPreviousStopOver = new HashMap<>(); // Tabela que armazena a parada anterior mais barata entre os vértices.
        Map<String, Boolean> visitedVertices = new HashMap<>();
        List<WeightedVertex> verticesNotVisited = new ArrayList<>();

        // Demarcação do custo inicial sobre o vértice de partida.
        cheapestPricesTable.put(initialVertex.getVertexName(), 0);
        WeightedVertex currentVertex = initialVertex;

        // <- Loop principal ->
        while(currentVertex != null){ // Executa até ficar nulo.
            // Marca o vértice atual como já visitado e o remove da tabela de não visitados.
            visitedVertices.put(currentVertex.getVertexName(), true);
            verticesNotVisited.remove(currentVertex);

            // Iteração sobre os vértices adjacentes
            for(WeightedVertex adjacentVertex : currentVertex.getAdjacentVertex().keySet()){
                if(visitedVertices.get(adjacentVertex.getVertexName()) == null){ // Se não foi visitado ainda, então, manda para dentro do vetor de não visitados.
                    verticesNotVisited.add(adjacentVertex);
                }

                int priceCurrentVertex = cheapestPricesTable.get(currentVertex.getVertexName()) // Cálculo do preço atual: valor que consta no vértice atual junto o adjacente.
                        + currentVertex.getAdjacentVertex().get(adjacentVertex);

                if(
                        (cheapestPricesTable.get(adjacentVertex.getVertexName()) == null)
                        || priceCurrentVertex < (cheapestPricesTable.get(adjacentVertex.getVertexName()))

                ){ // Caso não exista nada registrado na tabela de preços mais baratos ou o valor calculado é menor, então, atualizamos a tabela de preço mais barato e de ponto de parada anterior.
                    cheapestPricesTable.put(adjacentVertex.getVertexName(), priceCurrentVertex);
                    cheapestPricesPreviousStopOver.put(adjacentVertex.getVertexName(), currentVertex.getVertexName());
                }

            }

            // Verifica se o vetor não visitado ainda tem valores. Se sim, itera sobre eles e pega o de menor custo como atual. Caso contrário, coloca vértice atual como nulo.
            if(verticesNotVisited.isEmpty()){
                currentVertex = null;
            }
            else {
                for (WeightedVertex vertexNotVisited : verticesNotVisited) {
                    int menor = cheapestPricesTable.get(vertexNotVisited.getVertexName());
                    if (menor >= cheapestPricesTable.get(vertexNotVisited.getVertexName())) {
                        currentVertex = vertexNotVisited;
                    }
                }
            }
        }

        List<String> shortestPath = new ArrayList<>(); // Armazena o caminho exato entre um ponto de origem e destino.
        String currentNameVertex = finalVertex.getVertexName();

        // Loop que reconstroí o caminho exato mais barato de trás para frente, usando a tabela de parada anterior.
        while(!Objects.equals(currentNameVertex, initialVertex.getVertexName())){ // Se o nome do vértice atual é diferente do inicial a cada iteração, então, continue iterando.
            shortestPath.add(currentNameVertex);
            currentNameVertex = cheapestPricesPreviousStopOver.get(currentNameVertex); // Atualização do nome da variável atual.
        }

        shortestPath.add(initialVertex.getVertexName()); // Adição do nome do vértice inicial para completar o caminho exato.

        return shortestPath.reversed(); // Devolve o vetor do caminho exato invertido.
    }

}
