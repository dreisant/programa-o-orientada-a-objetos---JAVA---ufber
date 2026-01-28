package Sistema;
import java.util.ArrayList;

public class Carona extends Corrida
{
    private double valorOferecidoPorKm;

    public Carona(String horario, Trajeto trajeto, Veiculo veiculo, Motorista motorista, Cliente cliente, double valorPorKm)
    {
         super(horario, trajeto, veiculo, motorista, cliente);
         this.valorOferecidoPorKm = valorPorKm;
    }

    
    @Override
    public void calcularCorrida() {
        this.valor = trajeto.getDistancia() * valorOferecidoPorKm;
    }
    
     public void atualizarValorOferecidoPorKm(double novoValor) {
        this.valorOferecidoPorKm = novoValor;
        calcularCorrida();
    }
    
    @Override
    public void verificarMotoristas() {
        ArrayList<Motorista> motoristas = Motorista.listaMotoristas;
        for (Motorista m : motoristas) {
            if (m.getContrato().equalsIgnoreCase("prolabore")) {
            System.out.println("Motorista disponível para corrida pró-labore:");
            System.out.println("Nome: " + m.getNomeMotorista());
            System.out.println("Telefone: " + m.getTelefoneMotorista());
            System.out.println("Contrato: " + m.getContrato());
            System.out.println();
            }
        }
    }
}
