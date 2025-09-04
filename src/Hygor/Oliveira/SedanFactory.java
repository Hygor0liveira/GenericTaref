package Hygor.Oliveira;

public class SedanFactory implements CarFactory <Sedan> {

    @Override
    public Sedan createCar(String cor, String motor, int ano) {
        return new Sedan(cor, motor, ano);
    }
}
