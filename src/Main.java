import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<Carro> carros = new ArrayList<>();
    ArrayList<Moto> motos = new ArrayList<>();
    ArrayList<Caminhao>  caminhoes = new ArrayList<>();
    while(true){
        System.out.println("Digite o placa do veiculo: ");
        String placa = sc.nextLine();
        System.out.println("Digite o marca do veiculo: ");
        String marca = sc.nextLine();
        System.out.println("Digite o valor do veiculo: ");
        double preco = sc.nextDouble();
        sc.nextLine();
        System.out.println("Se houver desconto Digite o valor em porcetagem:");
        double desconto = sc.nextDouble();
        sc.nextLine();
        System.out.println("Qual o Veiculo que deseja cadastrar? ");
        System.out.println("1)Carro\n2)Moto\n3)Caminhão");
        System.out.println(":");
        int escolha = sc.nextInt();
        sc.nextLine();

        if (escolha == 1){
            System.out.println("Qual a Quantidade de Portas do Carro? ");
            int qtd_carro = sc.nextInt();
            sc.nextLine();
            System.out.println("Deseja ver a Quantidade de Portas ? (true/false)");
            boolean opcao_carro = sc.nextBoolean();
            sc.nextLine();
            Carro carronovo = new Carro(placa, marca, preco, qtd_carro, opcao_carro,desconto);
            carros.add(carronovo);
        }
        else if (escolha == 2){
            System.out.println("Quais a Cilindradas da Moto? ");
            int qtd_moto = sc.nextInt();
            sc.nextLine();
            System.out.println("Deseja ver em Cilindradas(true) ou em Cavalos de potencia(false)? ");
            boolean opcao_moto = sc.nextBoolean();
            sc.nextLine();
            Moto motonova = new Moto(placa, marca, preco, qtd_moto, opcao_moto,desconto);
            motos.add(motonova);
        }
        else if  (escolha == 3){
            System.out.println("Qual a Capacidade do caminhão em toneladas? ");
            double  capacidade = sc.nextDouble();
            sc.nextLine();
            System.out.println("Deseja Ver a Capacidade em toneladas(true) ou em kilos(false)? ");
            boolean opcao_caminhao = sc.nextBoolean();
            sc.nextLine();
            Caminhao caminhaonovo = new Caminhao(placa, marca, preco, capacidade, opcao_caminhao,desconto);
            caminhoes.add(caminhaonovo);
        }
        System.out.println("Deseja continuar (true/false)?");
        boolean continuar = sc.nextBoolean();
        sc.nextLine();
        if (!continuar){
            break;
        }

    }
        System.out.println("Todos os Carros: ");
        for (Carro carro : carros){
            carro.mostrarDados(carro.getDesconto(), carro.isOpcao());
            System.out.println("\n");
        }
        System.out.println("Todas as Motos: ");
        for (Moto moto : motos){
            moto.mostrarDados(moto.getDesconto(), moto.isOpcao());
            System.out.println("\n");
        }
        System.out.println("Todos os Caminhões: ");
        for (Caminhao caminhao : caminhoes){
            caminhao.mostrarDados(caminhao.getDesconto(), caminhao.isOpcao());
            System.out.println("\n");
        }


    }
}