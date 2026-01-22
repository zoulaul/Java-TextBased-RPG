# ⚔️ Java Text-Based RPG Arena

A turn-based battle game built in Java to demonstrate core Object-Oriented Programming (OOP) concepts and Game Logic.

## 📝 Project Overview
This project is a tactical command-line game where the user plays as a **Warrior** fighting against an intelligent AI **Mage**. The game features a dynamic combat loop, health management, and randomized damage calculations.

**Goal:** Defeat the enemy before your health reaches zero!

## 🚀 Key Features
* **Turn-Based Combat:** A fully functional game loop using `while` loops and state checks.
* **Player Choice:** Tactical decisions between **Attacking** (risk) and **Healing** (safety).
* **Smart Enemy AI:** The enemy reacts to player moves and fights back automatically.
* **Randomness (RNG):** Damage and healing are calculated using `java.util.Random` for unpredictable gameplay.
* **OOP Architecture:**
    * **Inheritance:** `Warrior` and `Mage` classes inherit from the abstract `GameCharacter` class.
    * **Encapsulation:** Health logic is protected using `private` variables and Getter/Setter methods.
    * **Polymorphism:** Each character has unique attack behaviors.

## 🕹️ How to Play
1.  Clone the repository to your local machine.
2.  Open the project in **IntelliJ IDEA**.
3.  Run the `Arena.java` file.
4.  Follow the console prompts:
    * Type `1` to **Attack**.
    * Type `2` to **Heal**.

## 💻 Code Example
Here is a snippet of the custom healing logic that prevents health from exceeding the maximum cap:

```java
public void heal(int amount) {
    this.health += amount;
    // Cap health so it doesn't exceed max
    if (this.health > this.maxHealth) {
        this.health = this.maxHealth;
    }
    System.out.println(this.name + " healed for " + amount + " HP!");
}