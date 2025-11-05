import java.util.ArrayList;
import java.util.List;

public class Main {

    static class No {
        int valor;
        No esquerda, direita;

        No(int valor) {
            this.valor = valor;
            this.esquerda = null;
            this.direita = null;
        }
    }

    static class ArvoreBinariaDeBusca {
        private No raiz;

        public void inserir(int valor) {
            raiz = inserirRec(raiz, valor);
        }

        // Alterado: permite inserir valores iguais (vai para a direita)
        private No inserirRec(No nodo, int valor) {
            if (nodo == null) {
                return new No(valor);
            }
            if (valor < nodo.valor) {
                nodo.esquerda = inserirRec(nodo.esquerda, valor);
            } else { // valor >= nodo.valor -> direita
                nodo.direita = inserirRec(nodo.direita, valor);
            }
            return nodo;
        }

        public void percursoEmOrdem() {
            percursoEmOrdemRec(raiz);
            System.out.println();
        }

        private void percursoEmOrdemRec(No nodo) {
            if (nodo == null) return;
            percursoEmOrdemRec(nodo.esquerda);
            System.out.print(nodo.valor + " ");
            percursoEmOrdemRec(nodo.direita);
        }

        public int alturaEmNiveis() {
            return alturaRec(raiz);
        }

        private int alturaRec(No nodo) {
            if (nodo == null) return 0;
            return 1 + Math.max(alturaRec(nodo.esquerda), alturaRec(nodo.direita));
        }

        public int alturaEmArestas() {
            int n = alturaEmNiveis();
            return (n == 0) ? -1 : n - 1;
        }

        public List<Integer> folhas() {
            List<Integer> resultado = new ArrayList<>();
            folhasRec(raiz, resultado);
            return resultado;
        }

        private void folhasRec(No nodo, List<Integer> lista) {
            if (nodo == null) return;
            if (nodo.esquerda == null && nodo.direita == null) {
                lista.add(nodo.valor);
                return;
            }
            folhasRec(nodo.esquerda, lista);
            folhasRec(nodo.direita, lista);
        }

        public void imprimirArvore() {
            imprimirRec(raiz, "", true);
        }

        private void imprimirRec(No nodo, String prefixo, boolean isTail) {
            if (nodo == null) return;
            if (nodo.direita != null) {
                imprimirRec(nodo.direita, prefixo + (isTail ? "│   " : "    "), false);
            }
            System.out.println(prefixo + (isTail ? "└── " : "┌── ") + nodo.valor);
            if (nodo.esquerda != null) {
                imprimirRec(nodo.esquerda, prefixo + (isTail ? "    " : "│   "), true);
            }
        }

        public No getRaiz() {
            return raiz;
        }
    }

    public static void main(String[] args) {
        String ra = "2403880";
        ArvoreBinariaDeBusca arvore = new ArvoreBinariaDeBusca();

        System.out.print("Sequência de inserção (dígitos do RA): ");
        StringBuilder sb = new StringBuilder();

        Integer anterior = null;
        for (int i = 0; i < ra.length(); i++) {
            int dig = Character.getNumericValue(ra.charAt(i));

            // Ignora apenas se o número for repetido e vier em sequência
            if (anterior != null && dig == anterior) {
                anterior = dig;
                continue;
            }

            arvore.inserir(dig);
            if (sb.length() > 0) sb.append(", ");
            sb.append(dig);

            anterior = dig;
        }

        System.out.println(sb.toString());

        System.out.println("\nEstrutura Final da Árvore Binária de Busca (visual):");
        arvore.imprimirArvore();

        System.out.println("\nCaracterísticas da Árvore Resultante:");
        No raiz = arvore.getRaiz();
        System.out.println("• Raiz: " + (raiz != null ? raiz.valor : "Árvore vazia"));
        System.out.println("• Folhas (nós sem filhos): " + arvore.folhas());
        System.out.println("• Altura (em níveis): " + arvore.alturaEmNiveis());
        System.out.println("• Altura (em arestas): " + arvore.alturaEmArestas());

        System.out.print("• Percurso Em Ordem (ordenado): ");
        arvore.percursoEmOrdem();
    }
}
