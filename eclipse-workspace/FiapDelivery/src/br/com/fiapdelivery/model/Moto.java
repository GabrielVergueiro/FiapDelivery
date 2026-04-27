package br.com.fiapdelivery.model;

import br.com.fiapride.model.Veiculo;


public class Moto extends Veiculo {
 
    private boolean temBau;
 

    public Moto(String placa, double capacidadeKg, boolean temBau) {
        super(placa, capacidadeKg);
        this.temBau = temBau;
    }
 
    public boolean isTemBau() {
        return temBau;
    }
 
    public void setTemBau(boolean temBau) {
        this.temBau = temBau;
    }
}