package Gerenciamento;

public interface Iadministrador{
    void cadastrarCliente(String nomeCompleto, String telefone, String cpf);
    void cadastrarMotorista(String nome, String telefone, String cpf, String contrato, String tipo, String modelo, String cor, String placa);

}
