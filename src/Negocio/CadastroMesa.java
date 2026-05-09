package Negocio;

import Negocio.Entities.Mesa;
import Negocio.Entities.Reserva;
import Repositorys.MesaRepositorio;
import Repositorys.ReservaRepositorio;

public class CadastroMesa {

    private MesaRepositorio repositorio = MesaRepositorio.getInstancia();
    private ReservaRepositorio reservaRepositorio = ReservaRepositorio.getInstancia();


    public void cadastrar(Mesa mesa){

        if(repositorio.estaCheia()){
            return;
        }

        if(mesa.getNumero() == null){
            return;
        }
        else if(repositorio.consultar(mesa.getNumero()) != null){
            return;
        }
        else if(mesa.getTipo() == null || mesa.getTipo().isBlank()){
            return;
        }
        else if(mesa.getStatus() == null || mesa.getStatus().isBlank()){
            return;
        }
        else if(!mesa.getTipo().equals("ITTF")&&!mesa.getTipo().equals("MDF")&&!mesa.getTipo().equals("MDP")){
            return;
        } else if(!mesa.getStatus().equals("Disponível") && !mesa.getStatus().equals("Em Manutenção") && !mesa.getStatus().equals("Ocupada")){
            return;
        }else{
            repositorio.adicionar(mesa);
        }
    }

    public void editar (Integer numero, String status){

        if(numero == null){
            return;
        }

        Mesa mesa = repositorio.consultar(numero);

        if(mesa!= null){
            if(status!=null && !status.isBlank()){
                if(!status.equals("Disponível") && !status.equals("Em Manutenção") && !status.equals("Ocupada")){
                    return;
                } else {
                    mesa.mudarStatus(status);
                }
                return;
            }
            return;
        }
        return;
    }

    public void remover(Integer numero){
        if(numero == null){
            return;
        }
        Mesa mesa = repositorio.consultar(numero);
        if(mesa == null){
            return;
        } else if (mesaTemReserva(numero) && mesa.getStatus().equals("Ocupada")){
            return;
        } else {
            repositorio.remover(numero);
        }
    }

    public String consultar(Integer numero){

        if(numero == null){
            return null;
        }
        Mesa mesa = repositorio.consultar(numero);
        if (mesa == null){
            return null;
        }
        else{
            return mesa.toString();
        }
    }

    public String listar(){
        return repositorio.listar();
    }

    public boolean mesaTemReserva(Integer id){
        Reserva[]listaDeReservas = reservaRepositorio.retornarLista();
        for(int i = 0; i<reservaRepositorio.retornarProximoEspaco();i++){
            Reserva r = listaDeReservas[i];
            if(r.getMesa()!=null && r.getMesa().getNumero().equals(id)){
                return true;
            }
        }
        return false;
    }
}
