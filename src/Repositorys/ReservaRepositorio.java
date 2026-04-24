package Repositorys;

import Entities.Mesa;
import Entities.Pessoa;
import Entities.Reserva;

import java.util.Locale;

public class ReservaRepositorio {
    private static Reserva[]listaDeReservas = new Reserva[80];
    private static int proximoEspaco = 0;


    public static void adicionarReserva(Reserva reserva){
        if(proximoEspaco>=listaDeReservas.length){
            System.out.println("Impossível adicionar reserva, número máximo excedido!");
        } else {
            listaDeReservas[proximoEspaco] = reserva;
            proximoEspaco++;
        }
    }
    public static void removerReserva(int id){

        boolean encontrada = false;
        for (int i = 0; i<proximoEspaco; i++){
            if(listaDeReservas[i].getId() == id){
                encontrada = true;
                listaDeReservas [i] = null;
                // Junta de novo a Lista
                for(int j = i ; j <proximoEspaco -1 ;j++){
                    listaDeReservas[j] = listaDeReservas[j+1];
                }
                proximoEspaco --;
                System.out.println("Reserva "+ id +" exlcuida!");
                break;
            }
        }
        if (!encontrada){
            System.out.println("Mesa" + id + " não existe!");
        }
    }
    public static String consultaReserva(int id) {
        String resultado = "Reserva não Encontrada!";
        for (int i = 0; i < proximoEspaco; i++) {
            if (listaDeReservas[i].getId() == id) {
                 return resultado = listaDeReservas[i].toString();
            }
        }
        return resultado;
    }

    public static String historicoReserva(String nome){
        StringBuilder sb = new StringBuilder();
        boolean encontrou= false;
        for (int i = 0 ; i< proximoEspaco ; i++){
            Reserva r = listaDeReservas[i];

            boolean ehAluno1 = (r.getAluno1() != null && r.getAluno1().getNome().equalsIgnoreCase(nome));
            boolean ehAluno2 = (r.getAluno2() != null && r.getAluno2().getNome().equalsIgnoreCase(nome));
            boolean ehInstrutor = (r.getInstrutor() != null && r.getInstrutor().getNome().equalsIgnoreCase(nome));

            if (ehAluno1 || ehAluno2 || ehInstrutor) {
                sb.append(r).append("\n");
                encontrou = true;
            }

        }
        if (!encontrou){
            sb.append("Nome não Encontrado!");
        }
        return sb.toString();
    }


}
