public class Veiculo{
    protected String placa;
    protected String marca;
    protected double preco;
    private boolean opcao;
    private double desconto;

    public boolean isOpcao() {
        return opcao;
    }

    public double getDesconto() {
        return desconto;
    }

    public Veiculo(String placa, String marca, double preco, boolean opcao, double desconto) {
        this.placa = placa;
        this.marca = marca;
        this.preco = preco;
        this.opcao = opcao;
        this.desconto = desconto;
    }
    public void mostrarDados(){
        System.out.println("Placa: " + this.placa);
        System.out.println("Marca: " + this.marca);
        System.out.println("Preço: " + this.preco);
    }
    public void mostrarDados(double desconto){
        System.out.println("Placa: " + this.placa);
        System.out.println("Marca: " + this.marca);
        System.out.println("Preço: " + this.preco);
        System.out.println("Preço com Desconto: " + (preco-(preco*(desconto/100))));
    }
}
