public class Moto extends Veiculo {
    private int cilindrada;

    public Moto(String placa, String marca, double preco, int cilindrada, boolean opcao, double desconto) {
        super(placa, marca, preco, opcao,desconto);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public void mostrarDados(double desconto){
        super.mostrarDados(desconto);
    }
    public void mostrarDados(double desconto, boolean opcao){
        if (opcao){
            super.mostrarDados(desconto);
            System.out.println("Em Cilindrada: " + cilindrada);
        }else{
            super.mostrarDados(desconto);
            System.out.println("Em Cavalo de Potência: " + (cilindrada/20));
            //Dividi por 20 por que é a media de motores populares.
        }
    }
}
