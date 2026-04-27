package br.com.fiapdelivery.model;

/**
 * Representa uma Rota de entrega.
 *
 * IMPORTANTE: o veiculo agora e do tipo "Veiculo" (classe pai),
 * entao aceita tanto Caminhao quanto Moto! (Polimorfismo)
 * Antes estava travado em "caminhao" - nao escalava!
 */
public class Rota {
 
    private static final br.com.fiapdelivery.model.Veiculo Veiculo = null;
	private Pacote pacote;
    private Veiculo veiculo; // Aceita qualquer veiculo, nao so caminhao!
 
    // Construtor
    public Rota(Pacote pacote, Veiculo veiculo) {
        this.pacote = pacote;
        this.veiculo = veiculo;
    }
 
    // Nome claro: iniciarEntrega (antes era "vai" - sem sentido!)
    public void iniciarEntrega() {
        System.out.println("Entregando pacote " + pacote.getCodigo()
                + " no veiculo de placa " + Veiculo.getPlaca()
                + " | Status: " + pacote.getStatus());
    }
 
    public Pacote getPacote() {
        return pacote;
    }
 
    public Veiculo getVeiculo() {
        return Veiculo;
    }
}