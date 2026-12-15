package repository;

import model.Vertex;

import java.util.Map;

public interface GraphRepository {
    // Função base do percurso em profundidade;
    public void depthFirstTraversal(Vertex vertex, Map<Vertex, Boolean> visitedVertices);
    // Função auxiliar que não tem tabela hash, mas instância ela chamando a função que recebe a tabela hash.
    public void depthFirstTraversal(Vertex vertex);
    public void breadthFirstTraversal(Vertex vertex);
}
