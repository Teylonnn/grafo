package model;

import repository.GraphRepository;
import repository.VertexRepository;

import java.util.*;

public class Graph implements GraphRepository {

    @Override
    public void depthFirstTraversal(Vertex vertex, Map<Vertex, Boolean> visitedVertices) {
         visitedVertices.put(vertex, true);
         System.out.println(vertex.getValorVertice());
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

    @Override
    public void breadthFirstTraversal(Vertex vertex) {
        Map<Vertex, Boolean> visitedVertices = new HashMap<>();
        Queue<Vertex> vertexToVisit = new LinkedList<>();

        visitedVertices.put(vertex, true);
        vertexToVisit.add(vertex);

        while(vertexToVisit.peek() != null){
            Vertex currentVertex = vertexToVisit.remove();

            System.out.println(currentVertex.getValorVertice());

            for(Vertex adjacentVertex : currentVertex.getAdjacentVertices()){
                if(!visitedVertices.containsKey(adjacentVertex)){
                    visitedVertices.put(adjacentVertex, true);
                    vertexToVisit.add(adjacentVertex);
                }
            }
        }
    }

}
