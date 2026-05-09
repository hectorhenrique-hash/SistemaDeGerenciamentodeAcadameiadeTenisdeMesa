package Negocio;

import Negocio.Entities.Mesa;
import Repositorys.MesaRepositorio;

public class CadastroMesa {

    private MesaRepositorio repositorio = MesaRepositorio.getInstancia();

    public void cadastrar(Integer numero, String tipo, String status){

        if(numero==null){
            return;
        }
        else if(repositorio.consultar(numero) != null){
            return;
        }
        else if(tipo == null || tipo.isBlank()){
            return;
        }
        else if(status == null || status.isBlank()){
            return;
        }
        else if(!tipo.equals("ITTF ")&&!tipo.equals("MDF")&&!tipo.equals("MDP")){
            return;
        } else if(!status.equals("Disponível") && !status.equals("Em Manutenção") && !status.equals("Ocupada")){
            return;
        }else{
            Mesa mesa = new Mesa(numero,tipo,status);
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
                if(!status.equals("Disponível") && !status.equals("Em Manutenção") && !status.equals("Ocupada!")){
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
        } else if (mesa.getStatus().equals("Ocupada")){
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
}
