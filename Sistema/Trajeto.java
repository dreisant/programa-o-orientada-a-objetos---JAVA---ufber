package Sistema;
import java.util.ArrayList;

public class Trajeto
{
    // variáveis de instância - substitua o exemplo abaixo pelo seu próprio
    private Endereco endPartida;
    private Endereco endDestino;
    private int distancia;
    
    public static ArrayList<Trajeto> listaTrajetos = new ArrayList<>();

    /**
     * Construtor para objetos da classe Trajeto
     */
    public Trajeto(Endereco endPartida, Endereco endDestino ,int distancia)
    {
        this.endPartida = endPartida;
        this.endDestino = endDestino;
        this.distancia = distancia;
        
        Trajeto trajetoCriado = new Trajeto(endPartida,endDestino, distancia);
        listaTrajetos.add(trajetoCriado);
    }
    
    public static Trajeto trajeto1 = new Trajeto(Endereco.endereco1, Endereco.endereco2, 22);
    public static Trajeto trajeto2 = new Trajeto(Endereco.endereco1, Endereco.endereco3, 15);
    public static Trajeto trajeto3 = new Trajeto(Endereco.endereco2, Endereco.endereco3, 12);
    public static Trajeto trajeto4 = new Trajeto(Endereco.endereco2, Endereco.endereco1, 18);
    public static Trajeto trajeto5 = new Trajeto(Endereco.endereco3, Endereco.endereco2, 13);
    public static Trajeto trajeto6 = new Trajeto(Endereco.endereco3, Endereco.endereco1, 16);
    
    static{
        listaTrajetos.add(trajeto1);
        listaTrajetos.add(trajeto2);
        listaTrajetos.add(trajeto3);
        listaTrajetos.add(trajeto4);
        listaTrajetos.add(trajeto1);
        listaTrajetos.add(trajeto6);
    }
    
    public Endereco getEndPartida()
    {
        return this.endPartida;
    }
    
    public Endereco getEndDestino()
    {
        return this.endDestino;
    }
    
    public int getDistancia()
    {
        return this.distancia;
    }
}
