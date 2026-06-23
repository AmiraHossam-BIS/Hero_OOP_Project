public class MagicHero extends Hero {

    // Constructor
    public MagicHero(String name, int health) {
        super(name, health); // تمرير الاسم والطاقة لكلاس الأب
    }

    // Method Overriding
    @Override
    public void attack() {
        System.out.println(name + " casts a powerful lightning spell! ⚡🔮");
    }
}