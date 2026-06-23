public class Main {
    public static void main(String[] args) {
        Hero warrior = new WarriorHero("Arthur", 150);
        Hero wizard = new MagicHero("Merlin", 100);

        System.out.println("--- ⚔️ Welcome to the Superhero Arena! 🔮 ---");
        System.out.println();
        warrior.attack();
        wizard.attack();

        System.out.println();
        System.out.println("--------------------------------------------");
    }
}