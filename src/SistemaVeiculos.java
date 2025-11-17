public class SistemaVeiculos {
    public static void main(String[] args) {

        Veiculo carro = new Carro("Toyota", "Corolla", 2020, 8);
        Veiculo moto = new Moto("Honda", "CB 650R", 2023);
        Veiculo caminhao = new Caminhao("Volvo", "FH 540", 2019);

        System.out.println("===== CARRO =====");
        carro.exibirDetalhes();
        carro.acelerar();

        System.out.println("\n===== MOTO =====");
        moto.exibirDetalhes();
        moto.acelerar();

        System.out.println("\n===== CAMINHÃO =====");
        caminhao.exibirDetalhes();
        caminhao.acelerar();
    }
}
