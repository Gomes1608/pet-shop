package main;

import static javax.swing.JOptionPane.*;


public class Main {
    public static void main(String[] args) {

        int opc=0;

        do {
            String menu = showInputDialog(null, """
                    1 - Cadastrar
                    2 - Registar serviço
                    3 - Calcular conta total
                    4 - Exibir relatório
                    5 - finalizar
                    """);
            opc = Integer.parseInt(menu);


            switch (opc){
                case 1 -> cadastrar();
                case 2 -> registrar();
                case 3 -> calcular();
                case 4 -> relatorio();
                case 5 -> System.out.println("Obrigado por usar nossos serviços !!!");
            }

        } while (opc!=5);

    }

    private static void relatorio() {
    }

    private static void calcular() {
    }

    private static void registrar() {
    }

    private static void cadastrar() {
        String menu = showInputDialog(null, """
                Qual o tipo do animal?
                [1] - Cachorro 
                [2] - Gato
                [3] - Pássaro
                """);
        int opc;
        opc = Integer.parseInt(menu);
        while (opc!=1 && opc!=2 && opc!=3){
            menu = showInputDialog(null, """
                Digite uma opção válida!
                Qual o tipo do animal?
                [1] - Cachorro 
                [2] - Gato
                [3] - Pássaro
                """);
            opc = Integer.parseInt(menu);
        }

    }
}
