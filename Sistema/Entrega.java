package Sistema;


import java.util.ArrayList;

public class Entrega extends Corrida
{

    private String nomeRemetente;
    private String telefoneRemetente;
    private String nomeDestinatario;
    private String telefoneDestinatario;


    public Entrega(String horario, Trajeto trajeto, Veiculo veiculo, Motorista motorista, Cliente cliente, String nomeRemetente, String telefoneRemetente, String nomeDestinatario, String telefoneDestinatario )
    {
        super(horario, trajeto, veiculo, motorista, cliente);
        this.nomeRemetente = nomeRemetente;
        this.telefoneRemetente = telefoneRemetente;
        this.nomeDestinatario = nomeDestinatario;
        this.telefoneDestinatario = telefoneDestinatario;
    }

    public String getNomeRemetente()
    {
        return this.nomeRemetente;
    }

    public String getTelefoneReemetente()
    {
        return this.telefoneRemetente;
    }

    public String getNomeDestinatario()
    {
        return this.nomeDestinatario;
    }

    public String getTelefoneDestinatario()
    {
        return this.telefoneDestinatario;
    }

    @Override
    public void calcularCorrida (){
        if (veiculo.getTipo().equals("carro")) {
            valor = trajeto.getDistancia() * 0.8;
        } else if (veiculo.getTipo().equals("moto")) {
            valor = trajeto.getDistancia() * 0.5;
        }
    }

    @Override
    public void verificarMotoristas() {
        ArrayList<Motorista> motoristas = Motorista.listaMotoristas;
        for (Motorista m : motoristas) {
            if (m.getContrato().equalsIgnoreCase("prolabore")) {
                System.out.println("Motorista disponível para entrega:");
                System.out.println("Nome: " + m.getNomeMotorista());
                System.out.println("Telefone: " + m.getTelefoneMotorista());
                System.out.println("Contrato: " + m.getContrato());
                System.out.println();
            }
        }
    }


}
