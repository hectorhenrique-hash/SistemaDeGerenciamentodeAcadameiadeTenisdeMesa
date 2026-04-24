package Repositorys;

import Entities.Mesa;

public class MesaRepositorio {

    private static Mesa[] listaDeMesas = new Mesa[8];
    private static int proximoEspaco = 0;

    public static void adicionarMesa(Mesa mesa){
        if(proximoEspaco>=listaDeMesas.length){
            System.out.println("Impossível adicionar mesa, número máximo excedido!");
        } else {
            listaDeMesas[proximoEspaco] = mesa;
            proximoEspaco++;
        }
    }
    public static void removerMesa(int numero){

        boolean encontrada = false;
        for (int i = 0; i<proximoEspaco; i++){
            if(listaDeMesas[i].getNumero() == numero){

                listaDeMesas [i] = null;
                // Junta de novo a Lista
                for(int j = i ; j <proximoEspaco -1 ;j++){
                    listaDeMesas[j] = listaDeMesas[j+1];
                }
                proximoEspaco --;
                System.out.println("Mesa "+ numero +" exlcuida!");
                break;


            }
        }
        if (!encontrada){
            System.out.println("Mesa" + numero + " não existe!");
        }

    }
    public static String consultaMesa(int numero) {
        String resultado = "Mesa não Encontrada!";
        for (int i = 0; i < proximoEspaco; i++) {
            if (listaDeMesas[i].getNumero() == numero) {
                resultado = listaDeMesas[i].toString();
            }

        }
        return resultado;
    }
    public static String listarTodasAsMesas(){
        StringBuilder sb = new StringBuilder();
        sb.append("LISTA DE MESAS: ");
            for(Mesa mesa: listaDeMesas){
                sb.append(mesa.toString());
            }
            return sb.toString();
        }
}
