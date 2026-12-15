package repository;

import java.util.Map;

public interface GraphRepository {
    // Função base do percurso em profundidade;
    public void depthFirstTraversal(VertexRepository vertex, Map<VertexRepository, Boolean> visitedVertices);
    // Função auxiliar que não tem tabela hash, mas instância ela chamando a função que recebe a tabela hash.
    public void depthFirstTraversal(VertexRepository vertex);
    public void breadthFirstTraversal(VertexRepository vertex);
}
