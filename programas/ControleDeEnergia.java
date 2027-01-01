import java.util.Scanner;

class ControleDeEnergia
{
   public static void main(String args[])
   {
      Scanner leia = new Scanner(System.in);
      
      int quantMeses, quantAlto = 0;
      double consumo, maiorConsumo = 0, somaConsumo = 0;
      
      System.out.print("Controle de Consumo de Energia Elétrica\nQuantidade de meses analisados: ");
      quantMeses = leia.nextInt();
      
      for(int i = 0; i < quantMeses; ++i)
      {
         System.out.printf("Consumo (kWh) do Mes %d: ", i+1);
         consumo = leia.nextDouble();
         
         somaConsumo += consumo;
         
         if(consumo > maiorConsumo)
            maiorConsumo = consumo;
            
         String classificacao = classificar(consumo, quantAlto);
         
         if(classificacao == "Alto Consumo")
            quantAlto++;
         
         System.out.println(classificacao);
      }
      
      System.out.printf("\nAnalise final\nConsumo total: %.2fkWh\nMedia de consumo: %.2fkWh\nQuant. de meses de Alto Consumo: %d\nMaior consumo registrado: %.2fkWh", somaConsumo, somaConsumo/quantMeses, quantAlto, maiorConsumo);
   }
   
   public static String classificar(double valor, int quantAlto)
   {
      if(valor <= 100)
         return ("Baixo consumo");
      else
         if(valor <= 200)
            return("Consumo moderado");
         else
         {
            quantAlto++;
            return("Alto Consumo");
         }
   }
   
}