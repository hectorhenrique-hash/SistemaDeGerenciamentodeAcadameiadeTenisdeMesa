package Negocio.Entities;

public abstract class Pessoa {
    private String nome;
    private String email;
    private String numero;
    private String cpf;

    public Pessoa(){}
    public Pessoa (String nome, String email, String numero, String cpf){
        this.nome = nome;
        this.email = email;
        this.numero = numero;
        this.cpf = cpf;
    }
    //Getters
    public String getNome(){
        return this.nome;
    }
    public String getEmail (){
        return this.email;
    }
    public String getNumero () {
        return this.numero;
    }
    public String getCpf (){
        return this.cpf;
    }

    //Setters
    public void setNome(String nome){
        this.nome = nome;
    }
    public void setCpf(String cpf){
        this.cpf = cpf;
    }
    public void setNumero(String numero){
        this.numero = numero;
    }
    public void setEmail(String email){
        this.email = email;
    }


}
