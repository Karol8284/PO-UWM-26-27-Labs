package Animal;

public class Animal {

    public static void present(Animal animal){
        System.out.println(animal);
        animal.makeSound();
    }

    public static void specialAction(
        Animal animal
    ){
        if(animal instanceof Dog){
            ((Dog) animal).digHole();
        }
        if(animal instanceof Cat){
            ((Cat) animal).climb();
        }
    }
    public static void makeSound(Animal animal) {
        animal.makeSound();
    }
    public static void identify(Animal animal) {
        System.out.println("Animal");
    }

     public void makeSound(){

         System.out.println("Making Sound");
     }

}
