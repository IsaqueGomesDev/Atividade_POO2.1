public class Carro extends Veiculo {
    private int qtd_de_portas;

    public Carro(String placa, String marca, double preco, int qtd_de_portas, boolean opcao, double desconto) {
        super(placa, marca, preco, opcao, desconto);
        this.qtd_de_portas = qtd_de_portas;
    }

    public int getQtd_de_portas() {
        return qtd_de_portas;
    }

    public void setQtd_de_portas(int qtd_de_portas) {
        this.qtd_de_portas = qtd_de_portas;
    }

    public void mostrarDados(double desconto){
        super.mostrarDados(desconto);
    }

    public void mostrarDados(double desconto, boolean opcao){
        if(opcao){
            super.mostrarDados(desconto);
            System.out.println("Número de Portas: " + qtd_de_portas);
        }
        else{
            super.mostrarDados(desconto);
        }
    }
}
