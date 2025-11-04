package morse;

/**
 * Impressão simples em ASCII da árvore. Método recursivo imprime "lado direito" em cima,
 * raiz no meio e "lado esquerdo" abaixo (rotacionada).
 */
public class TreePrinter {

    public static void printTree(MorseNode root) {
        printSubtree(root, "", true);
    }

    private static void printSubtree(MorseNode node, String prefix, boolean isRight) {
        if (node == null) return;
        // direita primeiro (aparece em cima)
        printSubtree(node.right, prefix + (isRight ? "        " : "│       "), true);

        System.out.println(prefix + (isRight ? "┌──── " : "└──── ") + (node.value == null ? "*" : node.value));

        // esquerda (aparece em baixo)
        printSubtree(node.left, prefix + (isRight ? "│       " : "        "), false);
    }
}
