package model;

import repository.GraphRepository;
import repository.VertexRepository;

import java.util.HashMap;
import java.util.Map;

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

    }

}
