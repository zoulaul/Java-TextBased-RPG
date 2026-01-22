// 1. Extends: "i am a child of game charachter. I get all your variables for free."
public class Warrior extends GameCharacter{

    //2. CONSTRUCTOR
    public Warrior(String name) {
        // 3. SUPER: "Hey Parent (GameCharacter), do the setup work for me."
        // we pass the name, and we set 150 as the max health for Warriors.
        super(name, 150);
    }
    //4. OVERRIDE: "I am finally defining what 'attack' means for Me."
    @Override
    public void attack(){
        System.out.println(getName()+" swings a giant axe! (physical Damage)");
    }
}