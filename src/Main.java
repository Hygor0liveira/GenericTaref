import Hygor.Oliveira.*;

public class Main {

public static void main(String[] args) {
    CarFactory<Sedan> sedanFactory = new SedanFactory();

    Car sedan1 = sedanFactory.createCar("Preto", "2.0 Turbo", 2024);
    Car sedan2 = sedanFactory.createCar("Branco", "1.6 Flex", 2022);

    sedan1.drive();
    System.out.println(sedan1.getInfo());

    sedan2.drive();
    System.out.println(sedan2.getInfo());

    CarFactory<Suv> SuvFactory = new SuvFactory();
    Car suv1 = SuvFactory.createCar("azul", "3.2",2025);
    suv1.drive();
    System.out.println(suv1.getInfo());
}
}