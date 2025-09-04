package Hygor.Oliveira;

public class Sedan implements Car {

    private String cor;
    private String motor;
    private int ano;

    public Sedan(String cor, String motor, int ano) {

        this.cor = cor;
        this.motor = motor;
        this.ano = ano;
    }

    @Override
    public void drive() {
        System.out.println("Dirigindo um Sedan");
    }

    @Override
    public String getInfo() {
        return "Sedan [Cor: " +cor + ",Motor: " + motor + ", ano: " +ano+"]";
    }
}
