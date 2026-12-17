package model;

import repository.VertexRepository;
import repository.WeightedVertexRepository;

import java.util.HashMap;
import java.util.Map;

public class WeightedVertex implements WeightedVertexRepository {
    private String vertexName;
    private Map<WeightedVertex, Integer> adjacentVertex;
    public WeightedVertex(String vertexName){
        this.vertexName = vertexName;
        this.adjacentVertex = new HashMap<>();
    }

    @Override
    public void addAdjacentVertex(WeightedVertex vertex, Integer weight) {
        getAdjacentVertex().put(vertex, weight);
    }

    public String getVertexName() {
        return vertexName;
    }

    public void setVertexName(String vertexName) {
        this.vertexName = vertexName;
    }

    public Map<WeightedVertex, Integer> getAdjacentVertex() {
        return adjacentVertex;
    }

    public void setAdjacentVertex(Map<WeightedVertex, Integer> adjacentVertex) {
        this.adjacentVertex = adjacentVertex;
    }

    @Override
    public String toString() {
        return String.format("{ %s }%n", getVertexName());
    }
}
