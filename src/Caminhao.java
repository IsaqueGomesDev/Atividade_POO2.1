public class Caminhao extends Veiculo {
    private double capacidade;
    public Caminhao(String placa, String marca, double preco, double capacidade, boolean opcao, double desconto){
        super(placa,marca,preco, opcao,desconto);
        this.capacidade = capacidade;
    }

    public double getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(double capacidade) {
        this.capacidade = capacidade;
    }
    public void mostrarDados(double desconto){
        super.mostrarDados(desconto);
        System.out.println("Capacidade em Toneladas: " + capacidade);
    }
    public void mostrarDados(double desconto, boolean opcao){
        if (opcao){
            super.mostrarDados(desconto);
            System.out.println("Capacidade em Toneladas: " + capacidade);
        }else{
            super.mostrarDados(desconto);
            System.out.println("Capacidade em Kilos: " + capacidade*1000);
        }
    }
}
