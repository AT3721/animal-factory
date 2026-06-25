package src;

public class FactoryDemo {
    public static void main(String[] args) {
        AnimalFactory animalFactory = new AnimalFactory();

        Animal a1 = animalFactory.getAnimal("Feline");
        System.out.println("Animal 1 sound: " + a1.makeSound());

        Animal a2 = animalFactory.getAnimal("Canine");
        System.out.println("Animal 2 sound: " + a2.makeSound());


    }
}
