package Negocio;

import Negocio.Entities.Instrutor;
import Negocio.Entities.Reserva;
import Repositorys.InstrutorRepositorio;
import Repositorys.ReservaRepositorio;

public class CadastroInstrutor {

    private InstrutorRepositorio repositorio = InstrutorRepositorio.getInstancia();
    private ReservaRepositorio reservaRepositorio = ReservaRepositorio.getInstancia();

    public void cadastrar(Instrutor instrutor){
        if(instrutor.getNome()==null||instrutor.getNome().isBlank()){
            System.out.println("Nome inválido!");
        }
        else if(instrutor.getCpf()==null || instrutor.getCpf().isBlank()){
            System.out.println("Cpf inválido!");
        }
        else if(instrutor.getCref() == null || instrutor.getCref().isBlank()){
            System.out.println("CREF inválido!");
        }
        else if(repositorio.consultar(instrutor.getCref()) != null){
            System.out.println("Instrutor com o mesmo CREF já registrado!");
        }
        else if(repositorio.estaCheia()){
            System.out.println("Quantidade máxima de instgrutores já presentes");
        } else {
            repositorio.adicionar(instrutor);
        }
    }

    public void editar (String cref, String novoNome, String novoNumero, String novoEmail){
        if (cref==null || cref.isBlank()){
            System.out.println("CREF inválido!");
            return;
        }
        Instrutor instrutor = repositorio.consultar(cref);

        if(instrutor==null){
            System.out.println("Instrutor de CREF "+ cref + "não encontrado!");
            return;
        } else {
            if(novoNome != null && !novoNome.isBlank()){
                instrutor.setNome(novoNome);
            }
            if(novoNumero!=null && !novoNumero.isBlank()){
                instrutor.setNumero(novoNumero);
            }
            if(novoEmail!=null && !novoEmail.isBlank()){
                instrutor.setEmail(novoEmail);
            }
        }
    }

    public void remover (String cref){
        if (cref==null || cref.isBlank()){
            System.out.println("CREF inválido!");
            return;
        }
        Instrutor instrutor = repositorio.consultar(cref);
        if (instrutor==null){
            System.out.println("Instrutor de CREF "+ cref + "não encontrado!");
        } else if(instrutorTemReserva(cref)){
            System.out.println("Não é possível remover instrutor com reserva ativa!");
        } else {
            repositorio.remover(cref);
        }
    }

    public String consultar (String cref){
        if (cref==null || cref.isBlank()){
            return null;
        }
        Instrutor instrutor = repositorio.consultar(cref);
        if (instrutor==null){
            return null;
        }
        return instrutor.toString();

    }
    private boolean instrutorTemReserva(String cref) {
        Reserva[] listaDeReservas = reservaRepositorio.retornarLista();
        for (int i = 0; i < reservaRepositorio.retornarProximoEspaco(); i++) {
            Reserva r = listaDeReservas[i];
            if ((r.getInstrutor() != null && r.getInstrutor().getCref().equals(cref))) {
                return true;
            }
        }
        return false;
    }
}
