package Repositorys;

import Negocio.Entities.Reserva;

public class ReservaRepositorio implements Repositorios<Reserva, String> {
    //Declaraçao da Instancia
    private static ReservaRepositorio instancia;

    //Atributos
    private static Reserva[] listaDeReservas = new Reserva[80];
    private static int proximoEspaco = 0;

    //Construtor
    private ReservaRepositorio() {}

    //Instanciação
    public static ReservaRepositorio getInstancia(){
        if (instancia == null){
            instancia = new ReservaRepositorio();
        }
        return instancia;
    }

    //Métodos da Interface
    @Override
    public void adicionar(Reserva reserva) {
        listaDeReservas[proximoEspaco] = reserva;
        proximoEspaco++;
    }
    @Override
    public void remover(String id) {
        for (int i = 0; i < proximoEspaco; i++) {
            if (listaDeReservas[i].getId().equals(id)) {
                for (int j = i; j < proximoEspaco - 1; j++) {
                    listaDeReservas[j] = listaDeReservas[j + 1];
                }
                listaDeReservas[proximoEspaco - 1] = null;
                proximoEspaco--;
                return;
            }
        }
    }

    @Override
    public Reserva consultar(String id) {
        for (int i = 0; i < proximoEspaco; i++) {
            if (listaDeReservas[i].getId().equals(id)) {
                return listaDeReservas[i];
            }
        }
        return null;
    }
    @Override
    public boolean estaCheia() {
        return proximoEspaco >= listaDeReservas.length;
    }
    @Override
    public String listar() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < proximoEspaco; i++) {
            sb.append(i+1+"- "+listaDeReservas[i]).append("\n");
        }
        return sb.toString();
    }
    // Método Extra
    public boolean alunoTemReserva(String idAluno) {
        for (int i = 0; i < proximoEspaco; i++) {
            Reserva r = listaDeReservas[i];
            if ((r.getAluno1() != null && r.getAluno1().getId().equals(idAluno)) ||
                    (r.getAluno2() != null && r.getAluno2().getId().equals(idAluno))) {
                return true;
            }
        }
        return false;
    }


}
