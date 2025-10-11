package org.example;
import classes.Cadastro;
import classes.Cadastro2;

public class Main {
    public static void main(String[] args) {

        Cadastro pf = new Cadastro();

        pf.setNome("Clayton Santana Nunciatto");
        pf.setCpf("221.924.888-74");
        pf.setRg(299178821);
        pf.mostrarDados();
        pf.pagamento();

        System.out.println("\n" + pf.getNome() + "\n" + pf.getCpf() + "\n" + pf.getRg());

        Cadastro2 pj = new Cadastro2("Pedro Alvares Cabral", 324257781, "332.415.478-74");
        pj.mostrarDados();

    }
}