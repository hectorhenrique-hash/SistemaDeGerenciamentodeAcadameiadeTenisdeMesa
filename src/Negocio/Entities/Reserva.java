package Negocio.Entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Reserva {

    private String id;
    private Instrutor instrutor;
    private Mesa mesa;
    private Aluno aluno1;
    private Aluno aluno2;
    private DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private LocalDateTime horario;

    //Negocio.Entities.Reserva aluno x aluno
    public Reserva( Instrutor instrutor, Mesa mesa, Aluno aluno, String horario){
        this.id = String.valueOf((int)(Math.random() * 9000) + 1000);
        this.instrutor = instrutor;
        this.mesa = mesa;
        this.aluno1 = aluno;
        this.horario = LocalDateTime.parse(horario,fmt1);
    }
    public Reserva(Aluno aluno1, Mesa mesa, Aluno aluno2,  String horario){
        this.id = String.valueOf((int)(Math.random() * 9000) + 1000);
        this.aluno1 = aluno1;
        this.mesa = mesa;
        this.aluno2 = aluno2;
        this.horario =LocalDateTime.parse(horario,fmt1);
    }

    public Instrutor getInstrutor() {
        return instrutor;
    }

    public Aluno getAluno1() {
        return aluno1;
    }

    public Aluno getAluno2() {
        return aluno2;
    }

    public String getId() {
        return id;
    }
    public Mesa getMesa(){
        return this.mesa;
    }
    public LocalDateTime getHorario() {
        return horario;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String toString(){
        if (this.instrutor == null){
            return "Negocio.Entities.Reserva: " + id + "Alunos: " + aluno1 + ", " + aluno2 + "Negocio.Entities.Mesa: " + mesa + ", " + horario.format(fmt1);
        }
        else {
            return "Negocio.Entities.Reserva: " + id + "Negocio.Entities.Aluno: " + aluno1 + ", Negocio.Entities.Instrutor: " + instrutor + "Negocio.Entities.Mesa: " + mesa + ", " + horario.format(fmt1);
        }
    }


}
