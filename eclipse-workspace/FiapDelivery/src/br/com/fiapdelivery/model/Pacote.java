package br.com.fiapdelivery.model;
 
/**
 * Representa um Pacote a ser entregue.
 * Atributos privados + metodos com nomes claros = Clean Code!
 */
public class Pacote {
 
    private String codigo;
    private double pesoKg;
    private String status;
 
    // Construtor
    public Pacote(String codigo, double pesoKg, String status) {
        this.codigo = codigo;
        this.pesoKg = pesoKg;
        this.status = status;
    }
 
    // Nome claro: atualizarStatus (antes era "muda" - horrivel!)
    public void atualizarStatus(String novoStatus) {
        this.status = novoStatus;
    }
 
    public String getCodigo() {
        return codigo;
    }
 
    public double getPesoKg() {
        return pesoKg;
    }
 
    public String getStatus() {
        return status;
    }
}