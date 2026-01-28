package Sistema;
import java.util.ArrayList;

/**
 * Escreva uma descrição da classe motorista aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
public class Motorista
{
    // variáveis de instância - substitua o exemplo abaixo pelo seu próprio
    private String nome; //(COMPLETO)
    private String telefone;
    private String cpf;
    private String contrato;
    private Veiculo veiculo;
    private String status;
    
    public static ArrayList<Motorista> listaMotoristas = new ArrayList<>();

    
    /**
     * Construtor para objetos da classe motorista
     */
    public Motorista(String nome,String telefone, String cpf, String contrato, String tipo, String modelo, String cor, String placa)
    {
        this.nome = nome;// inicializa variáveis de instância
        this.telefone = telefone;
        this.cpf = cpf ;
        this.contrato = contrato;
        this.veiculo = new Veiculo (tipo,modelo, cor, placa);
        this.status = "ativo";
        
        Motorista motoristaApp = new Motorista(nome,telefone,cpf, contrato, tipo, modelo, cor, placa);
        listaMotoristas.add(motoristaApp);
        
    }

    
    public String getNomeMotorista()
    {
        return this.nome;
    }
    
    public String getTelefoneMotorista()
    {
        return this.telefone;
    }
    
    public String getCpfMotorista()
    {
        return this.cpf;
    }
    
    public void setNomeMotorista(String NomeAtual){
        this.nome = NomeAtual;
        
    }
    
     public void setTelefoneMotorista(String TelefoneAtual){
        this.nome = TelefoneAtual;
        
    }
    
    public String setStatusMotorista(String statusAtual)
    {
        // escreva seu código aqui
        return this.status = statusAtual ;
    }
    
    public String getContrato()
    {
        return this.contrato;
    }
    
    public void cadastrarNovoVeiculo (String tipo, String modelo, String cor, String placa){
        this.veiculo = new Veiculo (tipo,modelo, cor, placa);
    }
    
    public void MostrarVeiculo(){
        System.out.println ("\n tipo de veiculo: " + veiculo.getTipo() + " - Modelo: "+ veiculo.getModelo() + " - Cor: "+ veiculo.getCor() + " - Placa: " + veiculo.getPlaca());
    }
    
    @Override
    public String toString() {
        return "Nome: " + this.nome + ", Telefone: " + this.telefone + ", Contrato: " + this.contrato;
    }
}
