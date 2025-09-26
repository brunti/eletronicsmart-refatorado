package model;

public class Cargo {
    private int idCargo;
    private String nome;
    private double salario;

    public Cargo() {}

    
    public Cargo(int idCargo, String nome, double salario) {
        this.idCargo = idCargo;
        this.nome = nome;
        this.salario = salario;
    }

    
    public Cargo(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public int getIdCargo() {
        return idCargo;
    }

    public void setIdCargo(int idCargo) {
        this.idCargo = idCargo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
