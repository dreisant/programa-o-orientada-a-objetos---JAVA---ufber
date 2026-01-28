package Sistema;


public class Cliente
{
    // variáveis de instância - substitua o exemplo abaixo pelo seu próprio
    private String nome;
    private String telefone;
    private String cpf;
    private Endereco endereco;
    private String status;

    /**
     * Construtor para objetos da classe cliente
     */
    public Cliente(String nomeCompleto, String telefone, String cpf)
    {
        // inicializa variáveis de instância
        this.nome = nomeCompleto;
        this.telefone = telefone;
        this.cpf = cpf;
        this.status = "ativo";

    }
    
    public String getNomeCliente()
    {
        // escreva seu código aqui
        return this.nome;
    }
    
    public String setNomeCliente(String NomeAtual)
    {
        // escreva seu código aqui
        return this.nome = NomeAtual ;
    }
    
    public String getTelefoneCliente()
    {
        // escreva seu código aqui
        return this.telefone;
    }
    
    public String setTelefoneCliente(String TelefoneAtual)
    {
        // escreva seu código aqui
        return this.telefone = TelefoneAtual ;
    }
    
    public String getcpfCliente()
    {
        // escreva seu código aqui
        return this.cpf;
    }
    
    public String setStatusCliente(String statusAtual)
    {
        // escreva seu código aqui
        return this.status = statusAtual ;
    }
    
    public String getStatusCliente()
    {
        // escreva seu código aqui
        return this.status;
    }
    
    public void adicionarCasa(int numero, String rua, String bairro){
        this.endereco = new Endereco (numero, rua, bairro);
        System.out.println ("\n Endereço: Rua" + endereco.getRua() + ","+ endereco.getNumero() + ","+ endereco.getBairro());
    } 
}
