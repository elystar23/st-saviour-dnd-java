
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Game {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
        System.out.println("   THE ENCHANTED HOLLOW");
        System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
        System.out.println("\nBeyond the ivy and the trees,\nlies a world nobody sees...\n");

        // Collect character information.
        System.out.print("What is your name, little traveler? ");
        String name = scanner.nextLine();

        System.out.println("\nChoose your role:");
        System.out.println("1. Woodland Fairy\n2. Cottage Witch\n3. Forest Elf");
        System.out.print("Role: ");
        String role = scanner.nextLine();

        while (!role.equals("1") && !role.equals("2") && !role.equals("3")) {
            System.out.print("Please choose 1, 2, or 3: ");
            role = scanner.nextLine();
        }

        if (role.equals("1")) {
            role = "Woodland Fairy";
        } else if (role.equals("2")) {
            role = "Cottage Witch";
        } else {
            role = "Forest Elf";
        }

        // Create character and print character sheet.
        Player player = new Player(name, role);
        player.printCharacterSheet();

        // Start the adventure.
        printDramaticText("✧ Chapter One: The Honeysuckle Cottage ✧");
        System.out.println();
        printDramaticText("You awake in a little cottage covered in ivy.");
        printDramaticText("The kettle whistles and rain kisses the windows.");
        printDramaticText("But something feels terribly wrong.\n");
        printDramaticText("The Moonblossom has disappeared.");
        printDramaticText("Without it, the magic of the Hollow will fade.");
        printDramaticText("You gather your belongings and wander into the woods.");

        System.out.print("\nPress Enter to begin your journey.");
        scanner.nextLine();

        // The first encounter.
        System.out.println();
        printDramaticText("✧ Chapter Two: The Mushroom Meadow ✧");
        System.out.println("          _..._");
        System.out.println("        .'     '.");
        System.out.println("       /  .   .  \\");
        System.out.println("      /___________\\");
        System.out.println("           | |");
        System.out.println("           |_|");
        System.out.println("      ♡  ✧  ♡  ✧  ♡\n");

        printDramaticText("A tiny fairy sits beneath a mushroom.");
        printDramaticText("\"Oh, " + player.name + "! We've been waiting for you.\"");
        printDramaticText("\"The woods are restless. Please be careful.\"");

        int difficulty = generateMonster();

        // Choose a dice mechanic.
        System.out.println("\nHow will you continue?");
        System.out.println("A - Accept a fairy's blessing (Advantage)");
        System.out.println("G - Ask a forest spirit for help (Guidance)");
        System.out.println("Enter - Trust your fate");
        String choice = scanner.nextLine();
        int roll = (int)(Math.random() * 20) + 1;

        // Advantage: keep the higher roll.
        if (choice.equals("A") || choice.equals("a")) {
            int secondRoll = (int)(Math.random() * 20) + 1;
            System.out.println("First roll: " + roll);
            System.out.println("Second roll: " + secondRoll);
            if (secondRoll > roll) {
                roll = secondRoll;
            }
            printDramaticText("The fairy sprinkles golden dust over you.");
            Ascii.drawD20(roll);

        // Guidance: add a d4.
        } else if (choice.equals("G") || choice.equals("g")) {
            int guidance = (int)(Math.random() * 4) + 1;
            Ascii.drawD20(roll);
            System.out.println("Forest spirit's blessing: +" + guidance);
            roll += guidance;
            printDramaticText("The wildflowers whisper words of encouragement.");
        } else {
            Ascii.drawD20(roll);
        }

        System.out.println("Final roll: " + roll);
        if (roll >= difficulty) {
            printDramaticText("The woodland creature allows you to pass.");
            printDramaticText("A trail of glowing petals appears before you.");
        } else {
            printDramaticText("The creature refuses to let you pass.");
            printDramaticText("You wander deeper into the unfamiliar woods.");
        }

        // The second encounter.
        System.out.println("\n⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
        printDramaticText("✧ Chapter Three: The Whispering Woods ✧");
        System.out.println();
        printDramaticText("The trees begin to whisper your name.");
        printDramaticText("An ancient enchantment falls upon you.");
        printDramaticText("You must find your way through the mist.");

        // Disadvantage: keep the lower roll.
        System.out.println("\nWoodland curse: Disadvantage\nRoll required: 8");
        System.out.print("Press Enter to roll.");
        scanner.nextLine();

        int firstRoll = (int)(Math.random() * 20) + 1;
        int secondRoll = (int)(Math.random() * 20) + 1;
        System.out.println("First roll: " + firstRoll);
        System.out.println("Second roll: " + secondRoll);
        roll = firstRoll;

        if (secondRoll < roll) {
            roll = secondRoll;
        }
        Ascii.drawD20(roll);

        if (roll >= 8) {
            printDramaticText("The mist disappears beneath your feet.");
            printDramaticText("You have escaped the woodland curse.");
        } else {
            printDramaticText("The mist grows thicker.");
            printDramaticText("A little moth guides you toward the moonlight.");
        }

        // The final encounter.
        System.out.println("\n⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
        printDramaticText("✧ Chapter Four: The Forgotten Fairy Garden ✧");
        System.out.println();
        System.out.println("       ✧     ♡     ✧");
        System.out.println("          \\  |  /");
        System.out.println("        --  (@)  --");
        System.out.println("          /  |  \\");
        System.out.println("             |");
        System.out.println("          \\  |  /");
        System.out.println("           \\ | /");
        System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹\n");

        printDramaticText("There it is. The Moonblossom.");
        printDramaticText("Its silver petals shimmer beneath the moon.");
        printDramaticText("But an ancient spell surrounds the flower.");
        printDramaticText("You must resist its magic to bring it home.");

        // Constitution saving throw.
        System.out.println("\nConstitution Saving Throw\nRoll required: 12");
        System.out.println("Constitution modifier: +" + player.constitution);
        System.out.print("Press Enter to roll.");
        scanner.nextLine();

        roll = (int)(Math.random() * 20) + 1;
        Ascii.drawD20(roll);
        roll += player.constitution;
        System.out.println("Final roll: " + roll + "\n");

        // Determine the ending.
        if (roll >= 12) {
            printDramaticText("The spell breaks into a thousand little stars.");
            printDramaticText("You gently gather the Moonblossom.");
            printDramaticText("The Hollow blooms once more.");
            printDramaticText("Fairies dance and flowers awaken.");
            printDramaticText("And you, " + player.name + ", are welcomed home.");

            System.out.println("\n⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
            System.out.println("    THE HOLLOW IS SAVED\n     Happily Ever After");
            System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
        } else {
            printDramaticText("The Moonblossom closes its silver petals.");
            printDramaticText("The garden slowly fades into the mist.");
            printDramaticText("You return to your little cottage.");
            printDramaticText("Perhaps the moon will favor you another night.");

            System.out.println("\n⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
            System.out.println("   THE HOLLOW MUST WAIT\n    Until We Meet Again");
            System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
        }

        System.out.println("\nWritten in the stars,\nremembered by the flowers.");
        System.out.println("\n       ♡ The End ♡");
        System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
    }

    // Print text slowly for dramatic effect.
    public static void printDramaticText(String text) {
        int delay = 25;
        for (char c : text.toCharArray()) {
            System.out.print(c);
            try {
                TimeUnit.MILLISECONDS.sleep(delay);
            } catch (InterruptedException e) {
                System.err.println("Interrupted: " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }
        System.out.println();
    }

    // Generate a random woodland encounter.
    public static int generateMonster() {
        int r = (int)(Math.random() * 6) + 1;
        System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");

        if (r == 1 || r == 2 || r == 3) {
            System.out.println("    THE MUSHROOM SPRITES\n      Roll required: 8");
            System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
            return 8;
        }
        if (r == 4 || r == 5) {
            System.out.println("     THE ENCHANTED FOX\n      Roll required: 12");
            System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
            return 12;
        }
        if (r == 6) {
            System.out.println("    THE ANCIENT FAE QUEEN\n      Roll required: 18");
            System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
            return 18;
        }
        return -1;
    }
}

class Player {
    // Character information.
    public String name;
    public String role;
    public int level;
    public int constitution;

    // Constructor.
    public Player(String name, String role) {
        this.name = name;
        this.role = role;
        this.level = 1;
        this.constitution = 2;
    }

    // Print character sheet.
    public void printCharacterSheet() {
        System.out.println("\n⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
        System.out.println("   YOUR LITTLE STORYBOOK");
        System.out.println("Name: " + name);
        System.out.println("Role: " + role);
        System.out.println("Level: " + level);
        System.out.println("Constitution: " + constitution);
        System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹\n");
    }
}
