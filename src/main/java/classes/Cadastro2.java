package classes;

public class Cadastro2 extends Clientes {

    private int rg;
    private String cpf;

    public Cadastro2(String nome, int rg, String cpf){

        this.nome = nome;
        this.rg = rg;
        this.cpf = cpf;
    }
    public void mostrarDados () {
        System.out.println("\n Nome: " + nome + "\n Cpf: " + cpf + "\n Rg: " + rg);
    }
}
