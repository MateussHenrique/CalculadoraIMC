/*Desafio: Fazer uma calculadora IMC utilizando:
        Scanner, if, else if
        IMC = peso / altura x altura
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double peso;
        double altura;
        double imc;

        System.out.println("Digite seu peso: ");
        peso = entrada.nextDouble();

        System.out.println("Digite sua altura: ");
        altura = entrada.nextDouble();

        imc = peso / (altura * altura);

        System.out.println("Seu IMC é: "+imc);

        if (imc < 18.5) {
            System.out.println("Abaixo do peso");
        } else if (imc <25){
            System.out.println("Peso normal");
        } else if (imc < 30){
            System.out.println("Acima do peso");
        } else {
            System.out.println("Você está obeso");
        }
        entrada.close();
    }
}