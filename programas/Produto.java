class Produto
{
   private String nome;
   private double preco;
   private int quantidade;
   
   public Produto(String nome, double preco, int quantidade)
   {
      this.nome = nome;
      this.preco = preco;
      this.quantidade = quantidade;
   }
   
   public void exibirDados()
   {
      System.out.printf("Produto: "+ nome +"\nPreco: "+ preco +"\nQuantidade: "+ quantidade +"\n");
   }
   
   public double calcularValorEstoque()
   {
      return preco*quantidade;
   }
   
   public void vender(int quantVenda)
   {
      if(quantVenda <= quantidade)
         quantidade -= quantVenda;
   }
   
}


class TesteProduto
{
   public static void main(String args[])
   {
      Produto contrabaixo = new Produto("Contrabaixo", 1604.94, 4);
      Produto ocarina = new Produto("Ocarina", 198.28, 24);
      
      System.out.println("Produtos Registrados ");
      contrabaixo.exibirDados();
      System.out.println();
      ocarina.exibirDados();
      
      System.out.printf("\nValor dos estoques\nContrabaixo: %.2f\nOcarina: %.2f\n", contrabaixo.calcularValorEstoque(), ocarina.calcularValorEstoque());
      
      System.out.println("\nUma ocarina foi vendida!");
      ocarina.vender(1);
      
      System.out.println("\nProdutos Registrados ");
      contrabaixo.exibirDados();
      System.out.println();
      ocarina.exibirDados();
      
      System.out.printf("\nValor dos estoques\nContrabaixo: %.2f\nOcarina: %.2f\n", contrabaixo.calcularValorEstoque(), ocarina.calcularValorEstoque());
   }
}