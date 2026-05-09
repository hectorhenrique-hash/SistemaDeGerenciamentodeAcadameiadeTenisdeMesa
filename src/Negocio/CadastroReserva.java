package Negocio;

import Negocio.Entities.Aluno;
import Negocio.Entities.Instrutor;
import Negocio.Entities.Mesa;
import Repositorys.ReservaRepositorio;

public class CadastroReserva {
    private ReservaRepositorio repositorio = ReservaRepositorio.getInstancia();

    public void cadastrar(Instrutor instrutor, Mesa mesa, Aluno aluno, String horario){
        if(mesa == null || aluno == null){
            System.out.println("Mesa e aluno são obrigatórios!");
            return;
        }else if(horario==null||horario.isBlank()){
            System.out.println("Horário Inválido!");
            return;
        }else if(repositorio.estaCheia()){
            System.out.println("Quantidade máxima de reservas atingidas!");
            return;
        }else if(mesa.getStatus().equals("Em Manutenção")){
            System.out.println("Mesa em manutenção não pode ser reservada");
        }

    }
}
