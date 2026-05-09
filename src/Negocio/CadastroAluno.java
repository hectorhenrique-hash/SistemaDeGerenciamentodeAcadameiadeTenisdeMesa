package Negocio;

import Negocio.Entities.Aluno;
import Negocio.Entities.Reserva;
import Repositorys.AlunoRepositorio;
import Repositorys.ReservaRepositorio;

public class CadastroAluno {

    private AlunoRepositorio repositorio = AlunoRepositorio.getInstancia();
    private ReservaRepositorio reservaRepositorio = ReservaRepositorio.getInstancia();

    public void cadastrar (Aluno aluno){

        if(aluno.getNome() == null || aluno.getNome().isBlank()){
            System.out.println("Nome inválido!");
            return;

        }
        else if(aluno.getCpf()==null||aluno.getCpf().isBlank()){
            System.out.println("CPF inválido!");
            return;

        }else if(aluno.getId()==null || aluno.getId().isBlank()){
            System.out.println("ID inválido!");
            return;
        }
        else if(repositorio.consultar(aluno.getId()) != null){
            System.out.println("Aluno de igual ID já registrado!");
            return;

        }else if(repositorio.estaCheia()){
            System.out.println("Quantidade máxima de alunos já presentes!");
            return;

        }else{
            repositorio.adicionar(aluno);
        }
    }

    public void editar(String id, String novoNome,String novoNumero,String novoEmail){

        Aluno aluno = repositorio.consultar(id);
        if (aluno != null){

            if(novoNome != null && !novoNome.isBlank()){
                aluno.setNome(novoNome);
            }
            if(novoNumero != null && !novoNumero.isBlank()) {
                aluno.setNumero(novoNumero);
            }
            if(novoEmail != null  && !novoEmail.isBlank()){
                aluno.setEmail(novoEmail);
            }
        }
    }

    public void remover (String id){
        if(id == null || id.isBlank()){
            System.out.println("ID inváldio!");
            return;
        }
        Aluno resultado = repositorio.consultar(id);
        if(resultado == null){
            System.out.println("Aluno de ID " +id+" não existente!");
            return;
        }
        else if(alunoTemReserva(id)){
            System.out.println("Não é possível remover aluno com reserva ativa");
            return;
        }else {
            repositorio.remover(id);
        }

    }

    public String consultar(String id){

        if(id == null || id.equals("")){
            System.out.println("ID inváldio!");
            return null;
        }
        Aluno resultado = repositorio.consultar(id);
        if(resultado == null){
            System.out.println("Aluno de ID " +id+" não existente!");
            return null;
        }else {
            return resultado.toString();
        }

    }
    public String listar(){
        return repositorio.listar();
    }

    private boolean alunoTemReserva(String idAluno) {
        Reserva[] listaDeReservas = reservaRepositorio.retornarLista();
        for (int i = 0; i < reservaRepositorio.retornarProximoEspaco(); i++) {
            Reserva r = listaDeReservas[i];
            if ((r.getAluno1() != null && r.getAluno1().getId().equals(idAluno)) ||
                    (r.getAluno2() != null && r.getAluno2().getId().equals(idAluno))) {
                return true;
            }
        }
        return false;
    }

}
