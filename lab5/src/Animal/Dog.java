package Animal;

public class Dog extends Animal {
    public Dog() {
        makeSound();
    }

    public void digHole(){
        System.out.println(this);
        System.out.println("digHole");
    }

    @Override
    public void makeSound() {
        super.makeSound();
        System.out.println("I'm a dog");
    }

    static void identify(Dog dog) {
        System.out.println("Dog");
    }
}
