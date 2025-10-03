

import java.util.*;

public class atividade02 {

    // Retorna prioridade dos operadores
    private static int prioridade(char op) {
        switch (op) {
            case '+':
            case '-': return 1;
            case '*':
            case '/': return 2;
        }
        return -1;
    }

    // Conversão Infixa -> Pós-fixa
    public static String infixaParaPosfixa(String expressao) {
        StringBuilder resultado = new StringBuilder();
        Stack<Character> pilha = new Stack<>();

        for (char c : expressao.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                resultado.append(c);
            } else if (c == '(') {
                pilha.push(c);
            } else if (c == ')') {
                while (!pilha.isEmpty() && pilha.peek() != '(') {
                    resultado.append(pilha.pop());
                }
                pilha.pop();
            } else {
                while (!pilha.isEmpty() && prioridade(c) <= prioridade(pilha.peek())) {
                    resultado.append(pilha.pop());
                }
                pilha.push(c);
            }
        }

        while (!pilha.isEmpty()) {
            resultado.append(pilha.pop());
        }

        return resultado.toString();
    }

    // Conversão Infixa -> Pré-fixa
    public static String infixaParaPrefixa(String expressao) {
        // Inverter a expressão
        StringBuilder reverso = new StringBuilder(expressao).reverse();
        StringBuilder expressaoInvertida = new StringBuilder();

        for (char c : reverso.toString().toCharArray()) {
            if (c == '(') expressaoInvertida.append(')');
            else if (c == ')') expressaoInvertida.append('(');
            else expressaoInvertida.append(c);
        }

        String posfixa = infixaParaPosfixa(expressaoInvertida.toString());
        return new StringBuilder(posfixa).reverse().toString();
    }

    // Avaliação de Pós-fixa
    public static int avaliarPosfixa(String expressao) {
        Stack<Integer> pilha = new Stack<>();

        for (char c : expressao.toCharArray()) {
            if (Character.isDigit(c)) {
                pilha.push(c - '0');
            } else {
                int b = pilha.pop();
                int a = pilha.pop();
                switch (c) {
                    case '+': pilha.push(a + b); break;
                    case '-': pilha.push(a - b); break;
                    case '*': pilha.push(a * b); break;
                    case '/': pilha.push(a / b); break;
                }
            }
        }
        return pilha.pop();
    }

    // Conversão Pós-fixa -> Infixa
    public static String posfixaParaInfixa(String expressao) {
        Stack<String> pilha = new Stack<>();

        for (char c : expressao.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                pilha.push(c + "");
            } else {
                String b = pilha.pop();
                String a = pilha.pop();
                pilha.push("(" + a + c + b + ")");
            }
        }
        return pilha.pop();
    }

    // Conversão Pós-fixa -> Pré-fixa
    public static String posfixaParaPrefixa(String expressao) {
        Stack<String> pilha = new Stack<>();

        for (char c : expressao.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                pilha.push(c + "");
            } else {
                String b = pilha.pop();
                String a = pilha.pop();
                pilha.push(c + a + b);
            }
        }
        return pilha.pop();
    }

    // Conversão Pré-fixa -> Infixa
    public static String prefixaParaInfixa(String expressao) {
        Stack<String> pilha = new Stack<>();

        for (int i = expressao.length() - 1; i >= 0; i--) {
            char c = expressao.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                pilha.push(c + "");
            } else {
                String a = pilha.pop();
                String b = pilha.pop();
                pilha.push("(" + a + c + b + ")");
            }
        }
        return pilha.pop();
    }

    // Conversão Pré-fixa -> Pós-fixa
    public static String prefixaParaPosfixa(String expressao) {
        Stack<String> pilha = new Stack<>();

        for (int i = expressao.length() - 1; i >= 0; i--) {
            char c = expressao.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                pilha.push(c + "");
            } else {
                String a = pilha.pop();
                String b = pilha.pop();
                pilha.push(a + b + c);
            }
        }
        return pilha.pop();
    }

    // Avaliação de Pré-fixa
    public static int avaliarPrefixa(String expressao) {
        Stack<Integer> pilha = new Stack<>();

        for (int i = expressao.length() - 1; i >= 0; i--) {
            char c = expressao.charAt(i);
            if (Character.isDigit(c)) {
                pilha.push(c - '0');
            } else {
                int a = pilha.pop();
                int b = pilha.pop();
                switch (c) {
                    case '+': pilha.push(a + b); break;
                    case '-': pilha.push(a - b); break;
                    case '*': pilha.push(a * b); break;
                    case '/': pilha.push(a / b); break;
                }
            }
        }
        return pilha.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe a expressão (apenas dígitos e operadores + - * /): ");
        String expressao = sc.nextLine().replaceAll("\\s+", "");

        System.out.println("Qual o tipo de notação? (1=Infixa, 2=Posfixa, 3=Prefixa)");
        int tipo = sc.nextInt();

        String infixa = "", posfixa = "", prefixa = "";
        int resultado = 0;

        switch (tipo) {
            case 1: // Infixa
                infixa = expressao;
                posfixa = infixaParaPosfixa(expressao);
                prefixa = infixaParaPrefixa(expressao);
                resultado = avaliarPosfixa(posfixa);
                break;
            case 2: // Pós-fixa
                posfixa = expressao;
                infixa = posfixaParaInfixa(expressao);
                prefixa = posfixaParaPrefixa(expressao);
                resultado = avaliarPosfixa(expressao);
                break;
            case 3: // Pré-fixa
                prefixa = expressao;
                infixa = prefixaParaInfixa(expressao);
                posfixa = prefixaParaPosfixa(expressao);
                resultado = avaliarPrefixa(expressao);
                break;
            default:
                System.out.println("Opção inválida!");
                return;
        }

        System.out.println("\nExpressões convertidas:");
        System.out.println("Infixa:   " + infixa);
        System.out.println("Pós-fixa: " + posfixa);
        System.out.println("Pré-fixa: " + prefixa);
        System.out.println("Resultado: " + resultado);
    }
}
