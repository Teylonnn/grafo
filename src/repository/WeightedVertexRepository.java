package repository;

import model.Vertex;
import model.WeightedVertex;

public interface WeightedVertexRepository {
    void addAdjacentVertex(WeightedVertex vertex, Integer weight);
}
