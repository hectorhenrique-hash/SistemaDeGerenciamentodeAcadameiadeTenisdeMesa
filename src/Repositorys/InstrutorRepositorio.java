package Repositorys;

import Entities.Aluno;
import Entities.Instrutor;

public class InstrutorRepositorio {
    private static Instrutor[]listaDeInstrutores = new Instrutor[8];
    private static int proximoEspaco = 0;

    public void adicionarInstrutor(Instrutor instrutor){
        if(proximoEspaco>= listaDeInstrutores.length){
            System.out.println("Impossível adicionar reserva, número máximo excedido!");
        } else {
            listaDeInstrutores[proximoEspaco] = instrutor;
            proximoEspaco++;
        }
    }
    public void removerInstrutor(String cref){
        boolean encontrada = false;
        for (int i = 0; i<proximoEspaco; i++){
            if (listaDeInstrutores[i].getCref().equals(cref)) {

                encontrada = true;
                String nomeExcluido = listaDeInstrutores[i].getNome();
                listaDeInstrutores[i] = null;

                // Junta de novo a Lista
                for (int j = i; j < proximoEspaco - 1; j++) {
                    listaDeInstrutores[j] = listaDeInstrutores[j + 1];
                }
                proximoEspaco--;
                System.out.println("Aluno " + nomeExcluido + " exlcuido!");
                break;
            }
        }

        if (!encontrada){
            System.out.println("Aluno " + cref + " não existe!");
        }
    }
}
