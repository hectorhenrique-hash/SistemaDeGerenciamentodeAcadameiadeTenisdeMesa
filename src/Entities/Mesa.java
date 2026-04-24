package Entities;

public class Mesa {

    int numero;
    String tipo;
    String status;

    public Mesa (int numero, String tipo, String status){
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
    public int getNumero(){
        return this.numero;
    }
    //Setters
    public void setNumero(int numero1){
        this.numero = numero1;
    }
    public String mudarStatus(String status){
        if ((!status.equals("Ocupada") && !status.equals("em Manutenção") && !status.equals("Disponível"))) {
            return null;
        }
        else{
            this.status = status;
            return "Status Atualizado para: " + status;
        }
    }
    @Override
    public String toString(){

        return "Mesa de Número: #" + this.numero + " do Tipo: " + this.tipo + "|| STATUS: " + this.status;

    }

}
