package Repositorys;

import Negocio.Entities.Instrutor;

public class InstrutorRepositorio implements Repositorios<Instrutor, String> {

    //Declaraçao da Instancia
    private static InstrutorRepositorio instancia;

    //Atributos
    private static Instrutor[] listaDeInstrutores = new Instrutor[8];
    private static int proximoEspaco = 0;

    //Construtor
    private InstrutorRepositorio(){}


    //Instanciação
    public static InstrutorRepositorio getInstancia(){
        if (instancia == null){
            instancia = new InstrutorRepositorio();
        }
        return instancia;
    }

    //Métodos da Interface
    @Override
    public void adicionar(Instrutor instrutor) {
        listaDeInstrutores[proximoEspaco] = instrutor;
        proximoEspaco++;
    }

    @Override
    public void remover(String cref) {
        for (int i = 0; i < proximoEspaco; i++) {
            if (listaDeInstrutores[i].getCref().equals(cref)) {
                for (int j = i; j < proximoEspaco - 1; j++) {
                    listaDeInstrutores[j] = listaDeInstrutores[j + 1];
                }
                listaDeInstrutores[proximoEspaco - 1] = null;
                proximoEspaco--;
                return;
            }
        }
    }

    @Override
    public Instrutor consultar(String cref) {
        for (int i = 0; i < proximoEspaco; i++) {
            if (listaDeInstrutores[i].getCref().equals(cref)) {
                return listaDeInstrutores[i];
            }
        }
        return null;
    }

    @Override
    public String listar() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < proximoEspaco; i++) {
            sb.append(i+1+"- "+listaDeInstrutores[i]).append("\n");
        }
        return sb.toString();
    }

    @Override
    public boolean estaCheia() {
        return proximoEspaco >= listaDeInstrutores.length;
    }
}