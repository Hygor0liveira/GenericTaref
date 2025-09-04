package Hygor.Oliveira;


public class SuvFactory implements CarFactory <Suv>{

    @Override
    public Suv createCar(String cor, String motor, int ano) {
        return new Suv(cor, motor, 4);
    }
}
