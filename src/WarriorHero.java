public class WarriorHero extends Hero {

    // Constructor
    public WarriorHero(String name, int health) {
        super(name, health); // استدعاء كونستركتور الأب لتمرير الاسم والطاقة
    }

    // Method Overriding
    @Override
    public void attack() {
        System.out.println(name + " slashes fiercely with a giant sword! ⚔️");
    }
}