public class Hero {
    // 1. Variables
    String name;
    int health;

    // 2. Constructor
    public Hero(String name, int health) {
        this.name = name;
        this.health = health;
    }

    // 3. Method
    public void attack() {
        System.out.println(name + " performs a basic attack!");
    }
}