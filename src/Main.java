// ABSTRACTION: this class cannot be instantiated directly
abstract class GameCharacter {
    // NEW: We change these variables to 'private'.
    // Now, only this file can see them. The 'Arena' cannot toouch them directly.
    private String name;
    private int health;
    private int maxhealth;

    //NEW: the Constructor
    // this runs Automatically when you create a new character.
    // it forces you to give a name and maxHealth immadiately.
    public GameCharacter(String name, int maxhealth) {
        this.name=name;            //'this.name' refers to private variable above
        this.maxhealth=maxhealth;
        this.health=maxhealth;    // it means you start with full health
    }
    // NEW: A 'Getter'
    // Since 'name' is private, we need a public method to let others READ it.
    public String getName() {
        return name;
        //New: Allows The Arena to check health without changing it
    }
    public int getHealth(){
        return this.health;
    }
    //NEW:The logic method
    // we don't have a 'setHealth'. Instead, we have 'takedamage'.
    // this protects us from negative health bugs.
    public void takeDamage(int damage) {
        this.health=this.health-damage;

        //The Safety Check (the whole point of Encapsulation!)
        if (this.health<0){
            this.health=0;
        }

        System.out.println(this.name+"took"+damage+"damage! Health:"+this.health);
    }
    public void heal(int amount){
        // 1.the math : increase current health
        this.health = this.health+amount;
        //2. the cap :make sure we didn't go too high!
        //" if health is greater than maxhealth .."
        if (this.health > this.maxhealth) {
            //"... then reset health back to maxHealth"
            this.health=this.maxhealth;

        }
        System.out.println(this.name + " healed for " + amount + "! Current Health: " + this.health);
    }
    public abstract void attack(); // abstract method: children Must impelement this
}