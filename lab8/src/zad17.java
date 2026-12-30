public class zad17 {
    private FakeDatabase database = new FakeDatabase();

    // trzeba sprawdzić usera, bo może być to problematyczne dla null, czy innego Blank
    public void saveUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User jest null");
        }
        if (user.getName() == null || user.getName().isBlank()) {
            throw new IllegalArgumentException("Imie nie moze byc puste");
        }

        database.save(user);
    }

    public static void main(String[] args) {
        zad17 app = new zad17();

        app.saveUser(new User("Jan"));

        try {

            app.saveUser(new User(""));
        } catch (IllegalArgumentException e) {
            System.out.println("Blad walidacji: " + e.getMessage());
        }
    }
}

class User {
    private String name;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class FakeDatabase {

    public void save(User user) {
        System.out.println("Zapisano: " + user.getName());
    }
}
