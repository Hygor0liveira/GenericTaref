package Hygor.Oliveira;

public class Suv implements  Car {
    private String cor;
    private String motor;
    private int tracao;

    public Suv(String cor, String motor, int tracao) {

        this.cor = cor;
        this.motor = motor;
        this.tracao = tracao;
    }

    public void drive() {
        System.out.println("Dirigindo um Suv");
    }

    @Override
    public String getInfo() {
        return "Sedan [Cor:" +cor + ",Motor: " +motor + ",tracao: " +tracao+"]";
    }
}
