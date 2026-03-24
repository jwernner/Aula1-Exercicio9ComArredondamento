/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula1.exercicio9comarredondamento;

import java.text.DecimalFormat;
import javax.swing.JOptionPane;

/**
 *
 * @author jwern
 */
public class Aula1Exercicio9ComArredondamento {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int massa;
        double altura,imc;
        massa = Integer.parseInt(JOptionPane.showInputDialog("Digite a sua massa em Kg:"));
        altura = Double.parseDouble(JOptionPane.showInputDialog("Digite a sua altura em metros:"));
        imc = massa / (altura * altura );
        DecimalFormat aproximador = new DecimalFormat( " 0.00 " );
        JOptionPane.showMessageDialog(null,"Seu IMC é: " + aproximador.format(imc));

    }
    
}
