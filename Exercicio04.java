// Nome: Davi Fernandes Alves
// Matrícula: 1261946667


import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
   Scanner scanner = new Scanner(System.in);

   System.out.println("Digite N : ");
   int N ;
   int contador= 1;
   N = scanner.nextInt();

   while (contador<=N) {
  
    System.out.println("Contagem concluida" + contador  );
    contador++;
    

 while (N <= 0) {
  System.out.println("Valor inválido. N deve ser maior que zero.");  

  scanner.close();
 }
        
    }
   }

   
    }

