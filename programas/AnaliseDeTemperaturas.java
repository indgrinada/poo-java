import java.util.Scanner;

class AnaliseDeTemperaturas
{
   public static void main(String args[])
   {
      Scanner leia = new Scanner(System.in);
      double temperaturas[] = new double[7];
      
      System.out.print("Analise de Temperaturas\n");
      
      for(int i = 0; i < 7; i++)
      {
         System.out.printf("Temperatura do dia %d: ", i+1);
         temperaturas[i] = leia.nextDouble();
      }
      
      System.out.printf("\nAnalise Finalizada!\nMaior temperatura: %.2f\nMenor temperatura: %.2f\nMedia: %.2f\nDias acima da media: %d dias", getMaior(temperaturas), getMenor(temperaturas), calculaMedia(temperaturas), calculaAcima(temperaturas));
   }
   
   public static double getMaior(double temperaturas[])
   {
      double maior = temperaturas[0];
      for(int i = 0; i < 7; i++)
      {
         if(temperaturas[i]>maior)
            maior = temperaturas[i];
      }
      return maior;
   }
   
   public static double getMenor(double temperaturas[])
   {
      double menor = temperaturas[0];
      for(int i = 0; i < 7; i++)
      {
         if(temperaturas[i]<menor)
            menor = temperaturas[i];
      }
      return menor;
   }
   
   public static double calculaMedia(double temperaturas[])
   {
      double soma = 0;
      for(int i = 0; i < 7; i++)
      {
         soma += temperaturas[i];
      }
      return soma/7;
   }
   
   public static int calculaAcima(double temperaturas[])
   {
      int quantAcima = 0;
      double media = calculaMedia(temperaturas);
      for(int i = 0; i < 7; i++)
      {
         if(temperaturas[i]>media)
            quantAcima++;
      }
      return quantAcima;
   }
}