package Sistema;

import java.util.ArrayList;

public class Endereco
{
    // variáveis de instância - substitua o exemplo abaixo pelo seu próprio
    private int numero;
    private String rua;
    private String bairro;

    
    public Endereco(int numero,  String rua, String bairro )
    {
        this.numero = numero;// inicializa variáveis de instância
        this.rua = rua;
        this.bairro = bairro;
    }
    
    public static Endereco endereco1 = new Endereco(121 , "R. Caetano Moura", "Federação");
    public static Endereco endereco2 = new Endereco(202, " R. Barão de Jeremoabo", "Ondina");
    public static Endereco endereco3 = new Endereco(303, "Av. Reitor Miguel Calmon", "Vale do Canela");

    public int getNumero()
    {
        return this.numero;
    }
    
    public String getRua()
    {
        return this.rua;
    }
    
    public String getBairro()
    {
        return this.bairro;
    }
    
    @Override
    public String toString() {
        return "Rua: " + rua + ", Número: " + numero + ", Bairro: " + bairro;
    }
}
