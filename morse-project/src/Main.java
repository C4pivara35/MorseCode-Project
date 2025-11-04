package morse;

import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final MorseTree tree = new MorseTree();

    public static void main(String[] args) {
        showHeader();
        boolean running = true;

        while (running) {
            showMenu();
            System.out.print("Escolha uma opção: ");
            String option = sc.nextLine().trim();

            switch (option) {
                case "1" -> translateTextToMorse();
                case "2" -> translateMorseToText();
                case "3" -> showTree();
                case "4" -> {
                    System.out.println("\nEncerrando o programa... Até logo!");
                    running = false;
                }
                default -> System.out.println("\n❌ Opção inválida. Tente novamente.\n");
            }
        }

        sc.close();
    }

    // === Estilo visual ===
    private static final String RESET = "\u001B[0m";
    private static final String BLUE = "\u001B[34m";
    private static final String CYAN = "\u001B[36m";
    private static final String YELLOW = "\u001B[33m";
    private static final String GREEN = "\u001B[32m";
    private static final String PURPLE = "\u001B[35m";

    private static void showHeader() {
        System.out.println(BLUE + "╔══════════════════════════════════════════════╗");
        System.out.println("║           TRADUTOR DE CÓDIGO MORSE           ║");
        System.out.println("╚══════════════════════════════════════════════╝" + RESET);
    }

    private static void showMenu() {
        System.out.println(YELLOW + "\n==================== MENU ====================\n" + RESET);
        System.out.println(GREEN + " [1] " + RESET + "Texto → Código Morse");
        System.out.println(GREEN + " [2] " + RESET + "Código Morse → Texto");
        System.out.println(GREEN + " [3] " + RESET + "Exibir árvore da tradução (caracteres do texto)");
        System.out.println(GREEN + " [4] " + RESET + "Sair");
        System.out.println(YELLOW + "==============================================\n" + RESET);
    }

    private static void translateTextToMorse() {
        System.out.print(CYAN + "\nDigite o texto que deseja traduzir: " + RESET);
        String input = sc.nextLine().trim().toUpperCase();
        if (input.isEmpty()) {
            System.out.println("⚠ Nenhum texto digitado.\n");
            return;
        }
        String morse = MorseTranslator.textToMorse(input);
        System.out.println(PURPLE + "\n⇨ Texto para Morse:" + RESET);
        System.out.println(morse);
    }

    private static void translateMorseToText() {
        System.out.print(CYAN + "\nDigite o código Morse (letras separadas por espaço, palavras por '/'): " + RESET);
        String input = sc.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println("⚠ Nenhum código digitado.\n");
            return;
        }
        String text = MorseTranslator.morseToText(input);
        System.out.println(PURPLE + "\n⇨ Morse para Texto:" + RESET);
        System.out.println(text);
    }

    private static void showTree() {
        System.out.print(CYAN + "\nDigite o texto para montar a árvore: " + RESET);
        String input = sc.nextLine().trim().toUpperCase();
        if (input.isEmpty()) {
            System.out.println("⚠ Nenhum texto digitado.\n");
            return;
        }
        tree.buildFromText(input);
        System.out.println(PURPLE + "\n⇨ Árvore construída a partir do texto '" + input + "':" + RESET);
        TreePrinter.printTree(tree.getRoot());
        System.out.println(GREEN + "\n(Legenda: '.' = esquerda | '-' = direita | '*' = nó vazio)\n" + RESET);
    }
}
