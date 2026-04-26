package Repositorys;

import Entities.Aluno;
import Entities.Pessoa;

public class AlunoRepositorio {
    private static Aluno[]listaDeAlunos = new Aluno[16];
    private static int proximoEspaco = 0;

    public void adicionarAluno(Aluno aluno){
        if(proximoEspaco>= listaDeAlunos.length){
            System.out.println("Impossível adicionar reserva, número máximo excedido!");
        } else {
            listaDeAlunos[proximoEspaco] = aluno;
            proximoEspaco++;
        }
    }
    public void removerAluno(String id){
        boolean encontrada = false;
        for (int i = 0; i<proximoEspaco; i++){
                if (listaDeAlunos[i].getId().equals(id)) {

                    encontrada = true;
                    String nomeExcluido = listaDeAlunos[i].getNome();
                    listaDeAlunos[i] = null;

                    // Junta de novo a Lista
                    for (int j = i; j < proximoEspaco - 1; j++) {
                        listaDeAlunos[j] = listaDeAlunos[j + 1];
                    }
                    proximoEspaco--;
                    System.out.println("Aluno " + nomeExcluido + " exlcuido!");
                    break;
                }
        }

        if (!encontrada){
            System.out.println("Aluno " + id + " não existe!");
        }
    }
}
