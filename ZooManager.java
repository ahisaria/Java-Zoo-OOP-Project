
public class ZooManager {
    public static void main(String[] args) {
        Animal lion = new Lion("Simba", 5);
        Animal elephant = new Elephant("Dumbo", 10);
        Animal monkey = new Monkey("George", 3);

        Animal[] zooAnimals = {lion, elephant, monkey};

        for (Animal animal : zooAnimals) {
            System.out.println(animal.getName() + " is " + animal.getAge() + " years old.");
            animal.makeSound();
            System.out.println();
        }
    }
}
