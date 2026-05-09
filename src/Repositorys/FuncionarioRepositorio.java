package Repositorys;

import Negocio.Entities.Funcionario;

public class FuncionarioRepositorio implements Repositorios<Funcionario, String> {

    //Declaraçao da Instancia
    private static FuncionarioRepositorio instancia;

    //Atributos
    private static Funcionario[] listaDeFuncionarios = new Funcionario[6];
    private static int proximoEspaco = 0;

    //Construtor
    private FuncionarioRepositorio(){}

    //Instanciação
    public static FuncionarioRepositorio getInstancia(){
        if(instancia==null){
            instancia = new FuncionarioRepositorio();
        }
        return instancia;
    }

    //Métodos da Interface
    @Override
    public void adicionar(Funcionario funcionario){
        listaDeFuncionarios[proximoEspaco] = funcionario;
        proximoEspaco++;
    }
    @Override
    public void remover(String id) {
        for (int i = 0; i < proximoEspaco; i++) {
            if (listaDeFuncionarios[i].getId().equals(id)) {
                for (int j = i; j < proximoEspaco - 1; j++) {
                    listaDeFuncionarios[j] = listaDeFuncionarios[j + 1];
                }
                listaDeFuncionarios[proximoEspaco - 1] = null;
                proximoEspaco--;
                return;
            }
        }
    }
    @Override
    public Funcionario consultar(String id) {
        for (int i = 0; i < proximoEspaco; i++) {
            if (listaDeFuncionarios[i].getId().equals(id)) {
                return listaDeFuncionarios[i];
            }
        }
        return null;
    }
    @Override
    public boolean estaCheia() {
        return proximoEspaco >= listaDeFuncionarios.length;
    }
    @Override
    public String listar() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < proximoEspaco; i++) {
            sb.append(i+1+"- "+listaDeFuncionarios[i]).append("\n");
        }
        return sb.toString();
    }
}
