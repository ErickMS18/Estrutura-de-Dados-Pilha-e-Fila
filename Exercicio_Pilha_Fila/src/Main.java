import java.util.Scanner;

public class Main {

    static class Pilha {
        private int capacidade;
        private int topo;
        private char[] dados;

        public Pilha(int capacidade) {
            this.capacidade = capacidade;
            this.topo = -1;
            this.dados = new char[capacidade];
        }

        public boolean Vazia() {
            return topo == -1;
        }

        public boolean Cheia() {
            return topo == capacidade - 1;
        }

        public void Empilhar(char valor) {
            if (Cheia()) {
                System.out.print("Pilha Cheia.");
            } else {
                topo = topo + 1;
                dados[topo] = valor;
            }
        }

        public char Desempilhar() {
            if (Vazia()) {
                return '\0';
            } else {
                char valor = dados[topo];
                topo = topo - 1;
                return valor;
            }
        }

    }

    static class Expressao {

        public static int verfDelimitadores(String expressao) {
            Pilha pilha = new Pilha(expressao.length());

            for (int i = 0; i < expressao.length(); i++) {
                char caractere = expressao.charAt(i);

                if (caractere == '(' || caractere == '{' || caractere == '[') {
                    pilha.Empilhar(caractere);
                } else if (caractere == ')' || caractere == '}' || caractere == ']') {

                    if (pilha.Vazia()) {
                        return 0;
                    }

                    char topo = pilha.Desempilhar();

                    if ((caractere == ')' && topo != '(') ||
                            (caractere == '}' && topo != '{') ||
                            (caractere == ']' && topo != '[')) {
                        return 0;
                    }
                }
            }

            return pilha.Vazia() ? 1 : 0;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a expressão: ");
        String expressao = scanner.nextLine();

        int resultado = Expressao.verfDelimitadores(expressao);

        if (resultado == 1) {
            System.out.println("Expressão válida");
        } else {
            System.out.println("Expressão Inválida");
        }
        scanner.close();

    }
}