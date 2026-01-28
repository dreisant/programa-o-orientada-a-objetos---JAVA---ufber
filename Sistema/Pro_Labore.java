package Sistema;
import java.util.ArrayList;

public class Pro_Labore extends Corrida
{

    public Pro_Labore(String horario, Trajeto trajeto, Veiculo veiculo, Motorista motorista, Cliente cliente)
    {
        super(horario, trajeto, veiculo, motorista, cliente );
    }

    @Override
    public void calcularCorrida() {
        if (veiculo.getTipo().equals("carro")) {
            valor = trajeto.getDistancia() * 1.3;
        } else if (veiculo.getTipo().equals("moto")) {
            valor = trajeto.getDistancia() * 1.0;
        }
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
