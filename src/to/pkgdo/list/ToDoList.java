/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package to.pkgdo.list;

import java.util.Scanner;

/**
 *
 * @author Aluno
 */
public class ToDoList {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);        
        int coisa = 0;
        int quant = 0;
        int conc;
        int excl;
        String[] tarefa = new String[10];
        boolean[] sla = new boolean[10];
        while (coisa == 0){

        System.out.println("=== Lista de Tarefas ===");
        System.out.println("1. Adicionar Tarefas");
        System.out.println("2. Listar Tarefas");
        System.out.println("3. Concluir Tarefa");
        System.out.println("4. Excluir Tarefa");
        System.out.println("5. Sair ");
        int escolha = scan.nextInt();
        scan.nextLine();
        switch (escolha) {
            case 1 -> {
                 if (quant >= tarefa.length) {
                System.out.println("A lista esta cheia!");
                } else {
                System.out.println("Adicione a tarefa: ");
                String tarefa2 = scan.nextLine();
                tarefa[quant] = tarefa2;
                quant++;
                System.out.println("Tarefa Adicionada");
                 }
                }
            case 2 -> {
            for (int i = 0; i<quant; i++){
                if(sla[i] == true){
                System.out.println( i+1 + " [X] " + tarefa[i]);
                }
                else {
                    System.out.println( i+1 + " [] " + tarefa[i]);
                }
        }
                }
            case 3 -> {
                System.out.println("Qual tarefa concluir?");
                conc = scan.nextInt();
                if (conc >= 1 && conc < quant){
                conc--;
                sla[conc] = true;
                System.out.println("Tarefa " + tarefa[conc] + " concluida");
                } else {
                System.out.println("Tarefa Invalida");
                }

                }
            case 4 -> {
                System.out.println("Qual excluir?");
              excl = scan.nextInt();  
              excl--;
                for (int i = excl; i < quant - 1; i++) {
                    tarefa[i] = tarefa[i + 1];
                }
                quant--;
                tarefa[quant] = null;
                System.out.println("Tarefa excluida");
                }
            case 5 -> {
                coisa++;
                }
        }
        
    }
    }
}
