package br.com.fiapdelivery.main;
 
import br.com.fiapdelivery.model.Caminhao;
import br.com.fiapdelivery.model.Moto;
import br.com.fiapdelivery.model.Pacote;
import br.com.fiapdelivery.model.Rota;
 
/**
 * Classe principal - testa o sistema FiapDelivery refatorado.
 */
public class Principal {
 
    public static void main(String[] args) {
 
        // Criando um caminhao usando o construtor (sem acesso direto aos atributos)
        Caminhao caminhao = new Caminhao("ABC-1234", 1000.0, 4);
 
        // Criando uma moto - a Rota agora aceita ela tambem!
        Moto moto = new Moto("XYZ-9999", 30.0, true);
 
        // Criando pacotes com construtor
        Pacote pacote1 = new Pacote("BR001", 10.5, "Pendente");
        Pacote pacote2 = new Pacote("BR002", 5.0, "Pendente");
 
        // Criando rotas - uma com caminhao, outra com moto
        Rota rota1 = new Rota(pacote1, caminhao);
        Rota rota2 = new Rota(pacote2, moto);
 
        // Iniciando as entregas
        rota1.iniciarEntrega();
        rota2.iniciarEntrega();
 
        // Atualizando o status do pacote
        pacote1.atualizarStatus("Entregue");
        System.out.println("Status atualizado: " + pacote1.getStatus());
 
        // Testando a validacao do setter (nao aceita valor negativo)
        System.out.println("\nTentando setar capacidade negativa:");
        caminhao.setCapacidadeKg(-500.0); // Deve exibir mensagem de erro
    }
}