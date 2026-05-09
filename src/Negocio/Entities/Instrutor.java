package Negocio.Entities;

public class Instrutor extends Pessoa {

    private String cref;

    public Instrutor(String nome, String email, String numero, String cpf, String cref){
        super(nome,email,numero,cpf);
        this.cref = cref;
    }
    public Instrutor (){
     super();
    }

    //Getters
    public String getCref (){
        return this.cref;
    }

    //Setters
    public void setCref(String cref){
        this.cref = cref;
    }

    //To String

    @Override
    public String toString() {
        return "Instrutor: " + this.getNome() + " CPF: " + this.getCpf() + " CREF: " + this.getCref() +" EMAIL: "+ this.getEmail() + " Número: " + this.getNumero();

    }
}
