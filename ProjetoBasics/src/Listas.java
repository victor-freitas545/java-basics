import java.util.ArrayList;
import java.util.List;

public class Listas {
    public static void main(String[] args) {

        //declarar uma lista com um tipo específico
        List<String> listaAlunos = new ArrayList<>();

        listaAlunos.add("Harry");
        listaAlunos.add("Rony");
        listaAlunos.add("Marcelo");
        listaAlunos.add("Bob");
        listaAlunos.add("Jax");

        //imprimir um elemento específico da lista
        System.out.println("Nome:" + listaAlunos.get(2));

        //descobrir se a lsit está vazia
        System.out.println(listaAlunos.isEmpty());

        //descobrir o index de um elemento
        int index = listaAlunos.indexOf("Bob");
        System.out.println("Index: " + index);

        //remover um elemento da lista
        listaAlunos.remove("Bob");

        //imprimir a lista através de um laço de repetição
        System.out.println("Lista de alunos...");
        for (String aluno: listaAlunos) {
            System.out.println(aluno);
        }

        //retorna a quantidade elementos da lista
        int tamanhoLista = listaAlunos.size();
        System.out.println("Tamanho da lista: " + tamanhoLista);

    }

}
