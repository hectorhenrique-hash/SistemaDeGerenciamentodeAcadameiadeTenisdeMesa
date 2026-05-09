package Repositorys;

import Negocio.Entities.Instrutor;
import Negocio.Entities.Mesa;

public class MesaRepositorio implements Repositorios<Mesa, Integer> {

    //Declaraçao da Instancia
    private static MesaRepositorio instancia;

    //Atributos
    private static Mesa[] listaDeMesas = new Mesa[8];
    private static int proximoEspaco = 0;

    //Construtor
    private MesaRepositorio(){}

    //Instanciação
    public static MesaRepositorio getInstancia(){
        if(instancia == null){
            instancia = new MesaRepositorio();
        }
        return instancia;
    }

    //Métodos da Interface
    @Override
    public void adicionar(Mesa mesa) {
        listaDeMesas[proximoEspaco] = mesa;
        proximoEspaco++;
    }
    @Override
    public void remover(Integer numero) {
        for (int i = 0; i < proximoEspaco; i++) {
            if (listaDeMesas[i].getNumero() == numero) {
                for (int j = i; j < proximoEspaco - 1; j++) {
                    listaDeMesas[j] = listaDeMesas[j + 1];
                }
                listaDeMesas[proximoEspaco - 1] = null;
                proximoEspaco--;
                return;
            }
        }
    }

    @Override
    public Mesa consultar(Integer numero) {
        for (int i = 0; i < proximoEspaco; i++) {
            if (listaDeMesas[i].getNumero() == numero) {
                return listaDeMesas[i];
            }
        }
        return null;
    }

    @Override
    public boolean estaCheia() {
        return proximoEspaco >= listaDeMesas.length;
    }

    @Override
    public String listar() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < proximoEspaco; i++) {
            sb.append(i+1+"- "+listaDeMesas[i]).append("\n");
        }
        return sb.toString();
    }
}
