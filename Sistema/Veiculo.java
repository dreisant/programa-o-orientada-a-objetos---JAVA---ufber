package Sistema;

/**
 * Escreva uma descrição da classe veiculo aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
public class Veiculo
{
    // variáveis de instância - substitua o exemplo abaixo pelo seu próprio
    private String tipo;
    private String modelo;
    private String cor;
    private String placa;

    /**
     * Construtor para objetos da classe veiculo
     */
    public Veiculo(String tipo, String modelo, String cor, String placa)
    {
        // inicializa variáveis de instância
        this.tipo = tipo;
        this.modelo = modelo;
        this.cor = cor;
        this.placa = placa; 
    }
    
    public String getTipo(){
        return this.tipo;
    }
    
    public String getModelo(){
        return this.modelo;
    }
    
    public String getCor(){
        return this.cor;
    }
    
    public String getPlaca(){
        return this.placa;
    }
    
}
