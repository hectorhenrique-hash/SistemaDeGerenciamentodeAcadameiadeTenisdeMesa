package Negocio.Entities;

public class Funcionario {

    String nome;
    String id;
    String cargo;
    String login;
    String senha;

    public Funcionario(String nome, String id,String cargo, String login, String senha){
        this.nome = nome;
        this.id = id;
        this.cargo = cargo;
        this.login = login;
        this.senha = senha;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
    public void setCargo(String cargo){
            this.cargo = cargo;

    }
    public void setLogin(String login){
        this.login = login;
    }
    public void mudarSenha(String login,String senha){

        if (login.equals(this.login)) {
            this.senha = senha;
        }
    }





}
