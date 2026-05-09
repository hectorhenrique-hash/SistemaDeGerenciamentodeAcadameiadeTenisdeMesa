package Repositorys;

import Negocio.Entities.Aluno;

public class AlunoRepositorio implements Repositorios<Aluno, String> {

    //Declaraçao da Instancia
    private static AlunoRepositorio instancia;

    //Atributos
    private static Aluno[] listaDeAlunos = new Aluno[16];
    private static int proximoEspaco = 0;

    //Construtor

    private AlunoRepositorio(){}

    //Instanciação
    public static AlunoRepositorio getInstancia(){
        if(instancia==null){
            instancia = new AlunoRepositorio();

        }return instancia;
    }
    //Métodos da Interface
    @Override
    public void adicionar(Aluno aluno) {
        listaDeAlunos[proximoEspaco] = aluno;
        proximoEspaco++;
    }

    @Override
    public void remover(String id) {
        for (int i = 0; i < proximoEspaco; i++) {
            if (listaDeAlunos[i].getId().equals(id)) {
                for (int j = i; j < proximoEspaco - 1; j++) {
                    listaDeAlunos[j] = listaDeAlunos[j + 1];
                }
                listaDeAlunos[proximoEspaco - 1] = null;
                proximoEspaco--;
                return;
            }
        }
    }

    @Override
    public Aluno consultar(String id) {
        for (int i = 0; i < proximoEspaco; i++) {
            if (listaDeAlunos[i].getId().equals(id)) {
                return listaDeAlunos[i];
            }
        }
        return null;
    }

    @Override
    public String listar() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < proximoEspaco; i++) {
            sb.append(i+1+"- "+listaDeAlunos[i]).append("\n");
        }
        return sb.toString();
    }

    @Override
    public boolean estaCheia() {
        return proximoEspaco >= listaDeAlunos.length;
    }
}