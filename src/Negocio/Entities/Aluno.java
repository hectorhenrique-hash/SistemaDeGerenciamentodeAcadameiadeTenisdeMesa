package Negocio.Entities;

public class Aluno extends Pessoa {
    private String id;
    public Aluno(String nome, String email, String numero, String cpf,String id){
        super(nome,email,numero,cpf);
        this.id = id;
    }
    public Aluno () {
        super();
    }

    //Getters
    public String getId(){
        return this.id;
    }

    //Setters
    public void setId(String id){
        this.id = id;
    }
    //To String

    public String toString(){
        return "Negocio.Entities.Aluno: " + this.getNome() + " CPF: " + this.getCpf() + " E-MAIL: " + this.getEmail() + " Número: " + this.getNumero();
    }



}
