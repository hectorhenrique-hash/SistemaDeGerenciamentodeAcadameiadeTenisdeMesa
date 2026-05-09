package Negocio.Entities;

import java.lang.classfile.constantpool.IntegerEntry;

public class Mesa {

    Integer numero;
    String tipo;
    String status;

    public Mesa (Integer numero, String tipo, String status){
        this.numero = numero;
        this.tipo = tipo;
        this.status = status;
    }

    //Getters
    public String getTipo(){
        return this.tipo;
    }
    public String getStatus(){
        return this.status;
    }
    public Integer getNumero(){
        return this.numero;
    }
    //Setters
    public void setNumero(Integer numero1){
        this.numero = numero1;
    }
    public void mudarStatus(String status) {
        this.status = status;
    }
    @Override
    public String toString(){

        return "Mesa de Número: #" + this.numero + " do Tipo: " + this.tipo + "|| STATUS: " + this.status;

    }

}
