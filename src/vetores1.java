import java.util.Scanner;

public class vetores1 {
    public static void main(String[] args) {
        System.out.println("primeira tarefa: ");
        primeiratarefa();

        System.out.println("Segunda tarefa: ");
        segundatarefa();

        System.out.println("Terceira tarefa: ");
        terceiratarefa();


    }

    private static void primeiratarefa(){
        Scanner sc = new Scanner(System.in);
        System.out.println("de um tamanho para o vetor: ");
        int valores = sc.nextInt();
        String[] nomes = new String[valores];
        sc.nextLine();

        for(int i = 0; i < nomes.length; i++){
            System.out.println("Digte o valor da posição " + i + " : ");
            String digitados = sc.nextLine();
            nomes[i] = digitados;
        }
        exibirvetor(nomes);

        for(int i = 0; i < nomes.length; i++){
            for(int j = i; j < nomes.length; j++){
                if(nomes[j].compareTo(nomes[i]) < 0){
                    String aux = nomes[i];
                    nomes[i] = nomes[j];
                    nomes[j] = aux;
                }
            }
        }
        System.out.println("Exibindo por ordem alfabetica: ");
        exibirvetor(nomes);


        System.out.println("Agora digite um nome: ");
        String nome = sc.nextLine();
        int vogais = 0;
           for(int i = 0; i < nome.length(); i++){
               char letra = nome.charAt(i);
               if(letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u'){
                   vogais++;
               }
           }
           System.out.println("Esse nome tem " + vogais + " vogais ");

    }
    private static void segundatarefa(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o tamanhho do vetor: ");
        int tamanho = sc.nextInt();
        int vetor[] = new int[tamanho];

        for(int i = 0; i < vetor.length; i++){
            System.out.println("Digite o valor da pocisão : " + i);
            vetor[i] = sc.nextInt();
        }

        for(int i = 0; i < vetor.length; i++){
                if(vetor[i] % 2 == 0){
                    vetor[i] = vetor[i] * 2;
                }else{
                    vetor[i] = (int) Math.pow(vetor[i], 2);
                }
        }
        exibirvetorint(vetor);
    }

    private static void terceiratarefa(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um nome: ");
        String nome = sc.nextLine();
        char[] vetor = nome.toCharArray();

        for (int i = vetor.length / 2; i >= 0; i--){
            char aux = vetor[i];
            vetor[i] = vetor[vetor.length - 1 - i];
            vetor[vetor.length - 1 - i] = aux;
        }
        System.out.println(vetor);
        sc.close();
        exibirvetor(vetor);
    }







    private static void exibirvetor(String[] nomes){
        for (int i = 0; i < nomes.length; i++){
            System.out.println(nomes[i]);
        }
    }
    private static void exibirvetorint(int[] vetor){
        for (int i = 0; i < vetor.length; i++){
            System.out.println(vetor[i]);
        }
    }
    private static void exibirvetor(char[] vetor){
            for (int i = 0; i < vetor.length; i++){
                System.out.println(vetor[i]);
            }
    }
}
