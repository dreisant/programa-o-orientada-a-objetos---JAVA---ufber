package Gerenciamento;

import Sistema.Cliente;
import Sistema.Motorista;
import java.util.ArrayList;


public class CadastroCliente implements Iadministrador
{
    private ArrayList<Cliente> clientes;
    private ArrayList<Motorista> motoristas;

    public CadastroCliente()
    {
        this.clientes = new ArrayList<>();
        this.motoristas = new ArrayList<>();
    }

    @Override
    public void cadastrarCliente(String nomeCompleto, String telefone, String cpf){
        Cliente c = new Cliente(nomeCompleto, telefone, cpf);
        clientes.add(c);
    }
    
    @Override
    public void cadastrarMotorista(String nome,String telefone, String cpf, String contrato, String tipo, String modelo, String cor, String placa){
        Motorista m = new Motorista(nome, telefone, cpf, contrato, tipo, modelo, cor, placa);
        motoristas.add(m);
    }
    
    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public ArrayList<Motorista> getMotoristas() {
        return motoristas;
    }
    
}
