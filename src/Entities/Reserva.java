package Entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Reserva {

    private int id;
    private Instrutor instrutor;
    private Mesa mesa;
    private Aluno aluno1;
    private Aluno aluno2;
    private DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private LocalDateTime horario;

    //Entities.Reserva aluno x aluno
    public Reserva(Instrutor instrutor, Mesa mesa, Aluno aluno, String horario){
        this.id = (int) Math.random()*49 +1;
        this.instrutor = instrutor;
        this.mesa = mesa;
        this.aluno1 = aluno;
        this.horario = LocalDateTime.parse(horario,fmt1);
    }
    public Reserva(Aluno aluno1, Mesa mesa, Aluno aluno2, LocalDateTime horario){
        this.aluno1 = aluno1;
        this.mesa = mesa;
        this.aluno2 = aluno2;
        this.horario = horario;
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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String toString(){
        if (this.instrutor == null){
            return "Entities.Reserva: " + id + "Alunos: " + aluno1 + ", " + aluno2 + "Entities.Mesa: " + mesa + ", " + horario.format(fmt1);
        }
        else {
            return "Entities.Reserva: " + id + "Entities.Aluno: " + aluno1 + ", Entities.Instrutor: " + instrutor + "Entities.Mesa: " + mesa + ", " + horario.format(fmt1);
        }
    }


}
