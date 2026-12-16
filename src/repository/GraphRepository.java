package repository;

import model.Vertex;

import java.util.Map;

public interface GraphRepository {
    // Função base do percurso em profundidade;
    public void depthFirstTraversal(Vertex vertex, Map<Vertex, Boolean> visitedVertices);
    // Função auxiliar que não tem tabela hash, mas instância ela chamando a função que recebe a tabela hash.
    public void depthFirstTraversal(Vertex vertex);
    // Função base do percurso em largura;
    public void breadthFirstTraversal(Vertex vertex);
    // Função base do busca em profundidade;
    public Integer depthFirstSearch(Vertex vertex, Map<Vertex, Boolean> visitedVertices, Integer soughtValue);
    // Função auxiliar que não tem tabela hash, mas instância ela chamando a função que recebe a tabela hash.
    public Integer depthFirstSearch(Vertex vertex,  Integer soughtValue);
    // Função base do busca em largura;
    public Integer breadFirstSearch(Vertex vertex, Integer soughtValue);
}
