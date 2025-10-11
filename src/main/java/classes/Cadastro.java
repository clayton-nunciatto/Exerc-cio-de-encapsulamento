package classes;

import org.w3c.dom.ls.LSOutput;

public class Cadastro extends Clientes {

    private int rg;
    private String cpf;

    @Override
    public void pagamento(){
        System.out.println("cartao");
    }

    public  void setNome(String nome) {this.nome = nome;}
    public  String getNome() {return nome;}

    public  void setRg(int rg) {this.rg = rg;}
    public  int getRg() {return rg;}

    public  void setCpf(String cpf) {this.cpf = cpf;}
    public  String getCpf() {return cpf;}

    public void mostrarDados(){
        System.out.println("\n Nome: " + nome + "\n Cpf: " + cpf + "\n Rg: " + rg);
    }
}

