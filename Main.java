import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Animal pet = null;

        System.out.println("=== TAMAGOTCHI V1 ===");
        System.out.println("Escolha o tipo de animal:");
        System.out.println("1 - Cachorro");
        System.out.println("2 - Gato");
        System.out.println("3 - Papagaio");
        System.out.print("Opção: ");
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1 -> pet = new Cachorro();
            case 2 -> pet = new Gato();
            case 3 -> pet = new Papagaio();
            default -> {
                System.out.println("Opção inválida!");
                System.exit(0);
            }
        }

        while (true) {
            pet.mostrarStatus();
            System.out.println("\nO que deseja fazer?");
            System.out.println("1 - Brincar");
            System.out.println("2 - Dormir");
            System.out.println("3 - Comer");
            System.out.println("4 - Cuidar da higiene");
            System.out.println("5 - Cuidar da saúde");
            System.out.println("6 - Sair");
            System.out.print("Escolha: ");
            int acao = sc.nextInt();

            switch (acao) {
                case 1 -> pet.brincar();
                case 2 -> pet.dormir();
                case 3 -> pet.comer();
                case 4 -> pet.cuidarHigiene();
                case 5 -> pet.cuidarSaude();
                case 6 -> {
                    System.out.println("Saindo do jogo...");
                    System.exit(0);
                }
                default -> System.out.println("Ação inválida!");
            }

            pet.validarEstado();
        }
    }
}
