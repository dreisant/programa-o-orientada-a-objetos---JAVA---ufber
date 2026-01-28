package Sistema;

import java.time.LocalTime;
import java.util.ArrayList;

public abstract class Corrida
{
    // variáveis de instância - substitua o exemplo abaixo pelo seu próprio
    protected LocalTime horario;
    protected double valor;//km
    protected Veiculo veiculo;
    protected Motorista motorista;
    protected Trajeto trajeto;
    protected Cliente cliente;
    
    private String nomeCliente;
    private String telefoneCliente;
    private String cpfCliente;
    private Endereco enderecoCliente;
    
    public static ArrayList<Corrida> historico = new ArrayList<>();


    public Corrida(String horario, Trajeto trajeto, Veiculo veiculo, Motorista motorista, Cliente cliente )
    {
        this.horario =  LocalTime.parse(horario);
        this.veiculo = veiculo;
        this.motorista = motorista;
        this.trajeto = trajeto;
        
        Historico.adicionarCorrida(this);
    }
    
    public Corrida(String nomeCompleto, String telefone, String cpf, String horario,Trajeto trajeto, String tipo, Veiculo veiculo, Motorista motorista )
    {
        this.horario =  LocalTime.parse(horario);
        this.veiculo = veiculo;
        this.motorista = motorista;
        this.trajeto = trajeto;
        this.nomeCliente = nomeCliente;
        this.telefoneCliente = telefoneCliente;
        this.cpfCliente = cpfCliente;
        
        Historico.adicionarCorrida(this);
    }
    
    public Corrida(String horario,Trajeto trajeto)
    {
        this.horario =  LocalTime.parse(horario);
        this.trajeto = trajeto;
       
    }

    public void verificaTrajetos(){
        ArrayList <Trajeto> trajetos = Trajeto.listaTrajetos;
        
        for (int i=0; i<trajetos.size(); i++){
            Trajeto t = trajetos.get(i);
            System.out.println("Trajeto " + (i+1) + ":");
            System.out.println("Partida: " + t.getEndPartida().toString());
            System.out.println("Destino: " + t.getEndDestino().toString());
            System.out.println("Distância: " + t.getDistancia() + " km");
            System.out.println();
        }
    
    }
    
    public abstract void verificarMotoristas ();

    public abstract void calcularCorrida( );
    
    public LocalTime getHorario( )
    { 
        return this.horario;
    }
    
    public static void mostrarHistorico() {
        for (Corrida c : historico) {
            System.out.println("--- Corrida ---");
            System.out.println("Horário: " + c.getHorario());
            System.out.println("De: " + c.trajeto.getEndPartida());
            System.out.println("Para: " + c.trajeto.getEndDestino());
            System.out.println("Veículo: " + c.veiculo.getTipo());
            System.out.println("Placa: " + c.veiculo.getPlaca());
            System.out.println("Cor: " + c.veiculo.getCor());
            System.out.println("Valor: R$" + c.valor);
            System.out.println();
        }
    }
    
}
