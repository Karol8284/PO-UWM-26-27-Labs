package Animal;

public class Cat extends Animal {
    public Cat() {
        makeSound();
    }
    public void climb(){
        System.out.println(this);
        System.out.println("climb");
    }


    @Override
    public void makeSound() {
        super.makeSound();
        System.out.println("I'm a cat");
    }
}
