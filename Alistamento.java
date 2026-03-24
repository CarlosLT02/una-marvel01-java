import java.util.Scanner;
public class Alistamento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\nDigite o nome do(a) recruta:");
        String nome = scanner.nextLine();
        System.out.println("ola, "+ nome + "!");
    System.out.println("digite o seu peso");
    double peso = scanner.nextDouble();
    System.out.println("O seu peso é"+peso+"kg");
if(peso<50){
System.out.println("você esta no peso ideal para o alistamento.");
    } else if (peso> 50 && peso< 100){
System.out.println("você esta dentro do peso ideal para o alistamento");
    }else{
        System.out.println("Você esta acima do peso ideal pro alistamento");
    }
    scanner.close();

        
    }
}
