package Gerenciamento;

import Sistema.Endereco;
import Sistema.Cliente;
import Sistema.Motorista;
import java.util.ArrayList;
import java.util.Iterator;

public class Administrador implements Iadministrador
{
    private String nome;
    private int matricula;
    private String cpf;

    private ArrayList <Cliente> clientes;
    private ArrayList <Motorista> motoristas;
    private ArrayList <Endereco > enderecos;
    
    public Administrador(String nome,int matricula, String cpf )
    {
        this.nome = nome;
        this.matricula = matricula;
        this.cpf = cpf;
        this.clientes = new ArrayList<>();
        this.motoristas = new ArrayList<>();
        this.enderecos = new ArrayList<>();
        
    }
    
    public String getNome( )
    {
        return this.nome;
    }
    
    public int getMatricula( )
    {
        return this.matricula;
    }
    
        public String getCpf( )
    {
        return this.cpf;
    }
    
    public void addCliente(Cliente c){
        clientes.add(c);
        
    }
    
    @Override
    public void cadastrarCliente(String nomeCompleto, String telefone, String cpf){
        Cliente c = new Cliente(nomeCompleto, telefone, cpf);
        clientes.add(c);
    }
    
    public void EditarCliente(String Nomebusca, String NomeAtual, String telefoneAtual ){
        for (int i=0; i<clientes.size(); i++){
          if (clientes.get(i).getNomeCliente().equals(Nomebusca)){
               clientes.get(i).setNomeCliente(NomeAtual);
               clientes.get(i).setTelefoneCliente(telefoneAtual);
          }
        }
    
    }
    
    public void bloquearCliente(String Nomebusca){
        for (int i=0; i<clientes.size(); i++){
            if (clientes.get(i).getNomeCliente().equals(Nomebusca)){
            clientes.get(i).setStatusCliente("bloqueado");
            }
        } 
    }
    
    
    public void removeCliente(String Nomebusca){
        Iterator<Cliente> iterator = clientes.iterator();
        while (iterator.hasNext()) {
        Cliente c = iterator.next();
            if (c.getNomeCliente().equals(Nomebusca)){
                 iterator.remove();   
            }
        }
    }
    
    @Override
    public void cadastrarMotorista(String nome,String telefone, String cpf, String contrato, String tipo, String modelo, String cor, String placa){
        Motorista m = new Motorista(nome, telefone, cpf, contrato, tipo, modelo, cor, placa);
        motoristas.add(m);
    }
    
    public void addMotorista(Motorista m){
        motoristas.add(m);
    }
    
     public void EditarMotorista(String Nomebusca, String NomeAtual, String telefoneAtual ){
        for (int i=0; i<clientes.size(); i++){
          if (motoristas.get(i).getNomeMotorista().equals(Nomebusca)){
               motoristas.get(i).setNomeMotorista(NomeAtual);
               motoristas.get(i).setTelefoneMotorista(telefoneAtual);
          }
        }
    
    }
    
    public void bloquearMotorista(String Nomebusca){
        for (int i=0; i<clientes.size(); i++){
            if (motoristas.get(i).getNomeMotorista().equals(Nomebusca)){
            motoristas.get(i).setStatusMotorista("bloqueado");
            }
        } 
    }
    
    
    public void removeMotorista(String Nomebusca){
        Iterator<Motorista> iterator = motoristas.iterator();
        while (iterator.hasNext()) {
        Motorista m = iterator.next();
            if (m.getNomeMotorista().equals(Nomebusca)){
                 iterator.remove();   
            }
        }
    }
    
}
