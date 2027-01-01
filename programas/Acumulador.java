import java.util.Scanner;

class Acumulador 
{
   private int quantidade;
   private double soma;
   
   public Acumulador()
   {
      this.quantidade = 0;
      this.soma = 0.0;
   }
   
   public void acumular(double valor)
   {
      this.soma += valor;
      this.quantidade++;
   }
   
   public double getSoma()
   {
      return soma;
   }
   
   public double getMedia()
   {
      return (soma/quantidade);
   } 
}

class TesteAcumulador
{
   public static void main(String args[])
   {
      double valor = -1;
      Acumulador acumulador = new Acumulador();
      Scanner dado = new Scanner(System.in);
      
      System.out.println("Acumulador de numeros");
      
      while(valor != 0)
      {
         System.out.print("Digite um valor para acumular ou digite 0 para finalizar: ");
         valor = dado.nextDouble();
         if(valor != 0)
         {
            acumulador.acumular(valor);
         }
      }
      
      System.out.printf("\nPrograma finalizado!\nSoma: %.2f\nMedia: %.2f", acumulador.getSoma(), acumulador.getMedia());
   }
}