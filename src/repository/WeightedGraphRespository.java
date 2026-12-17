package repository;

import model.Vertex;
import model.WeightedVertex;

import java.util.List;
import java.util.Map;

public interface WeightedGraphRespository {

    public List<String> dikAndShortestPath(WeightedVertex initialVertex, WeightedVertex finalVertex);

}
