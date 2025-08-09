import javax.swing.*;

public class ExMenu {
    public static void main(String[] args) {
        String menu = "" +
                "*** Menu de opções***" +
                "\n[1] Somar" +
                "\n[2] Imprimir Sequência" +
                "\n[3] Descobrir par ou ímpar" +
                "\n[4] Sair"+
                "***************************";


    int opcao = Integer.parseInt(JOptionPane.showInputDialog(menu));

    switch (opcao){
        case 1:
            int numA = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro número inteiro: "));
            int numB = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro número inteiro: "));
            int soma = numA + numB;
            //JOptionPane

            break;
        case 2:
            //sequencia
            break;
        case 3: //par impar
            break;
        case 4:
            //sair
        default:
            JOptionPane.showMessageDialog(null, "Até breve...");
    }

    }
}
