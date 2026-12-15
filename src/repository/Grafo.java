package repository;

import java.util.Map;

public interface Grafo {
    // Função base do percurso em profundidade;
    public void depthFirstTraversal(Vertice vertex, Map<Vertice, Boolean> visitedVertices);
    // Função auxiliar que não tem tabela hash, mas instância ela chamando a função que recebe a tabela hash.
    public void depthFirstTraversal(Vertice vertex);
    public void breadthFirstTraversal(Vertice vertex);
}
