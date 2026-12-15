package model;

import repository.VertexRepository;

import java.util.ArrayList;
import java.util.List;

public class Vertex implements VertexRepository {
    private int valorVertice;
    private List<Vertex> adjacentVertices;
    public Vertex(int valorVertice){
        this.valorVertice = valorVertice;
        this.adjacentVertices = new ArrayList<>();
    }

    @Override
    public void addAdjacentVertex(Vertex vertex) {
        getAdjacentVertices().add(vertex);
    }

    public int getValorVertice() {
        return valorVertice;
    }

    public void setValorVertice(int valorVertice) {
        this.valorVertice = valorVertice;
    }

    public List<Vertex> getAdjacentVertices() {
        return adjacentVertices;
    }

    public void setAdjacentVertices(List<Vertex> adjacentVertices) {
        this.adjacentVertices = adjacentVertices;
    }
}
