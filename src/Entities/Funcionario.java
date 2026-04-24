package Entities;

public class Funcionario {

    String nome;
    String cargo;
    String login;
    String senha;

    public Funcionario(String nome, String cargo, String login, String senha){
        this.nome = nome;
        this.cargo = cargo;
        this.login = login;
        this.senha = senha;
    }

    public String getNome(){
        return this.nome;
    }
    public String getCargo(){
        return this.cargo;
    }
    public String getLogin(){
        return this.login;
    }
    public String getSenha(){
        return this.senha;
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    public String setCargo(String cargo){
        if (!cargo.equals("Administrador") && !cargo.equals("Recepcionista")){
            return "Cargo Inválido";
        }
        else {
            this.cargo = cargo;
            return "Cargo Atualizado!";
        }
    }
    public void setLogin(String login){
        this.login = login;
    }
    public void mudarSenha(String login,String senha){

        if (login.equals(this.login)) {
            this.senha = senha;
        }
        else {
            System.out.println("Senha incorreta!");
        }
    }





}
