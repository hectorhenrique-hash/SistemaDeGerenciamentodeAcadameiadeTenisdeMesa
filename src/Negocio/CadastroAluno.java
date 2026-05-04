package Negocio;

import Negocio.Entities.Aluno;
import Repositorys.AlunoRepositorio;
import Repositorys.ReservaRepositorio;

public class CadastroAluno {

    private AlunoRepositorio repositorio = AlunoRepositorio.getInstancia();
    private ReservaRepositorio reservaRepositorio = ReservaRepositorio.getInstancia();

    public void cadastrar (String nome, String email, String numero, String cpf, String id){

        if(nome == null || nome.isBlank()){
            System.out.println("Nome obrigatório!");

        }else if(repositorio.consultar(id) != null){
            System.out.println("Aluno de igual ID já registrado!");

        }else if(repositorio.estaCheia()){
            System.out.println("Quantidade máxima de alunos já presentes!");

        }else{
            Aluno aluno = new Aluno(nome, email, numero, cpf, id);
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
        else if(reservaRepositorio.alunoTemReserva(id)){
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

}
