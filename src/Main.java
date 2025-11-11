import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner entradaDados = new Scanner(System.in);

        /* Exercicio 1: Leia um valor inteiro X (1 <= X <= 1000). Em seguida mostre os ímpares de 1 até X, um valor por linha, inclusive o
        X, se for o caso.*/

        System.out.println("Exercicio 1:");

        int x;

        System.out.print("Escreva o valor de X: ");
        x = entradaDados.nextInt();

        if (x>=1 && x<=1000){

            for (int i=1 ; i<=x ; i++){
                if (i % 2 != 0){
                    System.out.println(i);
                }
            }

        } else System.out.println("Digite um numero de 1 a 1000");

        /* Exercico 2: Leia um valor inteiro N. Este valor será a quantidade de valores inteiros Z que serão lidos em seguida.
Mostre quantos destes valores Z estão dentro do intervalo [10,20] e quantos estão fora do intervalo, mostrando
essas informações conforme exemplo (use a palavra "in" para dentro do intervalo, e "out" para fora do intervalo).*/


        System.out.println("Exercicio 2:");

        int n;
        int in= 0;
        int out= 0;

        System.out.print("Digite o valor de N: ");
        n= entradaDados.nextInt();

        System.out.print("Agora digite os valores de Z: ");
        for (int i=0 ; i<n ; i++){
            int z= entradaDados.nextInt();
            if (z >= 10 && z <= 20){
                in++;
            }else {
                out++;
            }
        }
        System.out.println(in + " in");
        System.out.println(out + " out");



        /* Exercicio 3:
        * Leia 1 valor inteiro N1, que representa o número de casos de teste que vem a seguir. Cada caso de teste consiste
de 3 valores reais, cada um deles com uma casa decimal. Apresente a média ponderada para cada um destes
conjuntos de 3 valores, sendo que o primeiro valor tem peso 2, o segundo valor tem peso 3 e o terceiro valor tem
peso 5.*/

        System.out.println("Execicio 3:");

        Locale.setDefault(Locale.US);

        int n1;
        double mediaP;

        System.out.print("Digite o valor de N1: ");
        n1 = entradaDados.nextInt();

        for (int i=0; i<n1 ; i++){

            System.out.print("Digite o primeiro valor: ");
            double v1= entradaDados.nextDouble();
            System.out.print("Digite o segundo valor: ");
            double v2= entradaDados.nextDouble();
            System.out.print("Digite o terceiro valor: ");
            double v3= entradaDados.nextDouble();

            mediaP = ((v1*2.0)+(v2*3.0)+(v3*5.0))/10.0;

            System.out.printf("Valores: %.1f" , v1 );
            System.out.printf(" %.1f" , v2);
            System.out.printf(" %.1f\n" , v3);
            System.out.printf("Media ponderada: %.1f\n" , mediaP);

        }



        /* Exercicio 4:
            * Fazer um programa para ler um número N2. Depois leia N pares de números e mostre a divisão do primeiro pelo
segundo. Se o denominador for igual a zero, mostrar a mensagem "divisao impossivel".*/

        System.out.println("Exercicio 4:");

        int n2;
        double p1,p2,divisao;

        System.out.print("Digite o valor de N2: ");
        n2 = entradaDados.nextInt();

        for (int i=0 ; i<n2 ; i++){

            System.out.print("Digite o primeiro valor: ");
            p1 = entradaDados.nextDouble();
            System.out.print("Agora digite o segundo valor: ");
            p2 = entradaDados.nextDouble();

            if (p2 != 0){
                divisao = p1/p2;
                System.out.printf("Resultado: %.1f\n" , divisao);
            } else System.out.println("Divisão impossivel");


        }


        /* Exercicio 5:
        * Ler um valor N3. Calcular e escrever seu respectivo fatorial. Fatorial de N = N * (N-1) * (N-2) * (N-3) * ... * 1.
Lembrando que, por definição, fatorial de 0 é 1. */

        System.out.println("Exercicio 5:");

        int n3;

        System.out.print("Digite o valor de N3: ");
        n3 = entradaDados.nextInt();

        if (n3 > 0){
            for (int i=n3-1 ; i>0 ; i--){
                n3 *= i;
            }
        } else if (n3 == 0) {
            n3= 1;
        } else {
            System.out.println("Numeros negativos sao invalidos");
        }

        System.out.println("Resultado: " + n3);



        /* Exercicios 6:
         * Ler um número inteiro N4 e calcular todos os seus divisores.*/

        System.out.println("Exercicio 6:");

        int n4;
        int div;

        System.out.print("Digite o valor de N4: ");
        n4= entradaDados.nextInt();

        for (int i=1; i<=n4 ; i++){
            div= n4 % i;

            if (div == 0) {
                System.out.println(i);
            }
        }

        /* Exercicio 7:
        * Fazer um programa para ler um número inteiro positivo N5. O programa deve então mostrar na tela N linhas,
começando de 1 até N. Para cada linha, mostrar o número da linha, depois o quadrado e o cubo do valor, conforme
exemplo. */

        System.out.println("Exercicio 7: ");

        int n5;
        int q;
        int c;

        System.out.print("Digite o valor de N5: ");
        n5= entradaDados.nextInt();

        for (int i=1 ; i<=n5 ; i++){
            System.out.print(i + " ");
            q= (int)Math.pow(i , 2);
            c= (int)Math.pow(i , 3);
            System.out.print(q + " ");
            System.out.println(c);
        }

        entradaDados.close();

    }
}