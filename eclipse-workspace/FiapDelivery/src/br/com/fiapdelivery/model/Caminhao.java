package br.com.fiapdelivery.model;
 
/**
 * Representa um Caminhao.
 * Herda os atributos placa e capacidadeKg da classe Veiculo.
 */
public class Caminhao extends Veiculo {
 
    private int numeroEixos;
 

    public Caminhao(String placa, double capacidadeKg, int numeroEixos) {
        super(placa, capacidadeKg);
        this.numeroEixos = numeroEixos;
    }
 
    public int getNumeroEixos() {
        return numeroEixos;
    }
 
    public void setNumeroEixos(int numeroEixos) {
        this.numeroEixos = numeroEixos;
    }
}