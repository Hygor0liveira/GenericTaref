package Hygor.Oliveira;

public interface CarFactory  <T extends Car> {
    T createCar(String cor, String motor, int ano);
}
