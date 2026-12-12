// Scanner lets me collect what the player types.
import java.util.Scanner;

// TimeUnit lets me slow down the dialogue.
import java.util.concurrent.TimeUnit;

public class Game {

    // This is where my game starts.
    // static = I don't need to create a Game object.
    // void = this method doesn't give back a value.
    // String[] args = an array that can hold text passed into the program.
    public static void main(String[] args) {

        // new creates a Scanner.
        // System.in means I'm getting input from the keyboard.
        Scanner scanner = new Scanner(System.in);

        // println prints something and goes to the next line.
        // \n makes a new line.
        System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
        System.out.println("   THE ENCHANTED HOLLOW");
        System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
        System.out.println("\nBeyond the ivy and the trees,\nlies a world nobody sees...\n");

        // print stays on the same line so the player can type beside the question.
        System.out.print("What is your name, little traveler? ");

        // String stores words or text.
        // nextLine() takes whatever the player types before pressing Enter.
        // = stores that answer in the variable name.
        String name = scanner.nextLine();

        System.out.println("\nChoose your role:");
        System.out.println("1. Woodland Fairy\n2. Cottage Witch\n3. Forest Elf");
        System.out.print("Role: ");

        // Even though they're typing a number, nextLine() reads it as text.
        String role = scanner.nextLine();

        // while keeps repeating something until the condition becomes false.
        // ! means NOT.
        // && means AND.
        // Basically, if they didn't type 1, 2, or 3, ask them again.
        // I use while because I don't know how many times they'll get it wrong.
        // An if statement would only check once.
        while (!role.equals("1") && !role.equals("2") && !role.equals("3")) {
            System.out.print("Please choose 1, 2, or 3: ");

            // Replaces their old answer with their new answer.
            role = scanner.nextLine();
        }

        // = gives a variable a value.
        // == checks if two primitive values are equal, like numbers.
        // .equals() checks if two Strings contain the same text.
        // I use .equals() here because role is a String.

        // if checks the first condition.
        // else if checks another condition if the first one wasn't true.
        // else is what happens if neither condition was true.
        if (role.equals("1")) {
            role = "Woodland Fairy";
        } else if (role.equals("2")) {
            role = "Cottage Witch";
        } else {
            role = "Forest Elf";
        }

        // Player is my class and player is the name of my object.
        // new creates the actual character.
        // I'm giving it the name and role the player chose.
        Player player = new Player(name, role);

        // Calls the method that displays the character's information.
        player.printCharacterSheet();

        // printDramaticText is my own method at the bottom of the code.
        // Instead of printing everything at once, it prints letter by letter.
        printDramaticText("✧ Chapter One: The Honeysuckle Cottage ✧");

        // Empty println makes a blank line.
        System.out.println();

        printDramaticText("You awake in a little cottage covered in ivy.");
        printDramaticText("The kettle whistles and rain kisses the windows.");
        printDramaticText("But something feels terribly wrong.\n");
        printDramaticText("The Moonblossom has disappeared.");
        printDramaticText("Without it, the magic of the Hollow will fade.");
        printDramaticText("You gather your belongings and wander into the woods.");

        // nextLine() makes the game wait until the player presses Enter.
        // I don't need to save their answer because I just want the game to pause.
        System.out.print("\nPress Enter to begin your journey.");
        scanner.nextLine();

        // First encounter.
        System.out.println();
        printDramaticText("✧ Chapter Two: The Mushroom Meadow ✧");

        // I need two backslashes to display one backslash in Java.
        System.out.println("          _..._");
        System.out.println("        .'     '.");
        System.out.println("       /  .   .  \\");
        System.out.println("      /___________\\");
        System.out.println("           | |");
        System.out.println("           |_|");
        System.out.println("      ♡  ✧  ♡  ✧  ♡\n");

        // player.name gets the name I saved inside my Player object.
        // + lets me combine the player's name with the dialogue.
        // \" lets me put quotation marks inside my text.
        printDramaticText("A tiny fairy sits beneath a mushroom.");
        printDramaticText("\"Oh, " + player.name + "! We've been waiting for you.\"");
        printDramaticText("\"The woods are restless. Please be careful.\"");

        // int stores whole numbers.
        // generateMonster() picks a random creature and gives me its difficulty.
        // difficulty saves that number so I can use it later.
        int difficulty = generateMonster();

        System.out.println("\nHow will you continue?");
        System.out.println("A - Accept a fairy's blessing (Advantage)");
        System.out.println("G - Ask a forest spirit for help (Guidance)");
        System.out.println("Enter - Trust your fate");

        // Saves whatever option the player chooses.
        String choice = scanner.nextLine();

        // Math.random() gives me a random decimal from 0 to less than 1.
        // double is a data type that can hold decimals.
        // Multiplying by 20 gives me a decimal from 0 to less than 20.
        // (int) gets rid of the decimal part, giving me 0-19.
        // +1 makes it 1-20 because a dice can't roll a 0.
        // Example: 0.73 * 20 = 14.6, becomes 14, then +1 = 15.
        int roll = (int)(Math.random() * 20) + 1;

        // ADVANTAGE: roll twice and keep the bigger number.
        // || means OR.
        // This lets the player type either capital A or lowercase a.
        if (choice.equals("A") || choice.equals("a")) {

            // roll already holds my first dice roll.
            // secondRoll holds my second dice roll.
            // I need two variables so I can compare the two numbers.
            int secondRoll = (int)(Math.random() * 20) + 1;

            System.out.println("First roll: " + roll);
            System.out.println("Second roll: " + secondRoll);

            // > means greater than.
            // If roll is 5 and secondRoll is 17, roll becomes 17.
            // If roll is already bigger, nothing changes.
            // That's why I don't need an else here.
            if (secondRoll > roll) {
                roll = secondRoll;
            }

            printDramaticText("The fairy sprinkles golden dust over you.");

            // Ascii is the class my teacher provided.
            // drawD20 displays the dice with whatever number roll contains.
            Ascii.drawD20(roll);

        // GUIDANCE: add a random number from 1-4 to the original roll.
        // else if means this only gets checked if they didn't choose advantage.
        } else if (choice.equals("G") || choice.equals("g")) {

            // Same idea as the d20, except this dice only has 4 sides.
            int guidance = (int)(Math.random() * 4) + 1;

            Ascii.drawD20(roll);
            System.out.println("Forest spirit's blessing: +" + guidance);

            // += means add something to the variable's current value.
            // Same thing as roll = roll + guidance.
            // Example: roll is 10 and guidance is 3, so roll becomes 13.
            roll += guidance;

            printDramaticText("The wildflowers whisper words of encouragement.");
        } else {

            // If they didn't choose A or G, they just get their normal roll.
            Ascii.drawD20(roll);
        }

        System.out.println("Final roll: " + roll);

        // >= means greater than OR equal to.
        // If the difficulty is 12, rolling 12 or anything higher works.
        // Using == would mean ONLY 12 works.
        // Using > would mean 12 itself doesn't count.
        if (roll >= difficulty) {
            printDramaticText("The woodland creature allows you to pass.");
            printDramaticText("A trail of glowing petals appears before you.");
        } else {
            printDramaticText("The creature refuses to let you pass.");
            printDramaticText("You wander deeper into the unfamiliar woods.");
        }

        // The next chapter is outside the if and else.
        // This means the story continues whether they passed or failed.

        // Second encounter.
        System.out.println("\n⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
        printDramaticText("✧ Chapter Three: The Whispering Woods ✧");
        System.out.println();
        printDramaticText("The trees begin to whisper your name.");
        printDramaticText("An ancient enchantment falls upon you.");
        printDramaticText("You must find your way through the mist.");

        // DISADVANTAGE: roll twice and keep the smaller number.
        System.out.println("\nWoodland curse: Disadvantage\nRoll required: 8");
        System.out.print("Press Enter to roll.");
        scanner.nextLine();

        // firstRoll saves the first random number.
        // secondRoll saves the second random number.
        int firstRoll = (int)(Math.random() * 20) + 1;
        int secondRoll = (int)(Math.random() * 20) + 1;

        // I can use the name secondRoll again because the previous one
        // was inside a different set of curly brackets.
        // Variables created inside a block only exist in that block.
        // This is called scope.

        System.out.println("First roll: " + firstRoll);
        System.out.println("Second roll: " + secondRoll);

        // Makes roll equal to my first dice roll.
        // I don't put int again because I already created roll earlier.
        // I'm just changing its value.
        roll = firstRoll;

        // < means less than.
        // If firstRoll is 17 and secondRoll is 5, roll becomes 5.
        // Basically the opposite of advantage.
        if (secondRoll < roll) {
            roll = secondRoll;
        }

        Ascii.drawD20(roll);

        // This encounter always requires an 8 or higher.
        // I don't need generateMonster() because the difficulty isn't random.
        if (roll >= 8) {
            printDramaticText("The mist disappears beneath your feet.");
            printDramaticText("You have escaped the woodland curse.");
        } else {
            printDramaticText("The mist grows thicker.");
            printDramaticText("A little moth guides you toward the moonlight.");
        }

        // Final encounter.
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

        // SAVING THROW: roll a d20 and add the character's constitution.
        System.out.println("\nConstitution Saving Throw\nRoll required: 12");

        // Gets the constitution number from my Player class.
        System.out.println("Constitution modifier: +" + player.constitution);
        System.out.print("Press Enter to roll.");
        scanner.nextLine();

        // Replaces the previous dice roll with a new random roll.
        roll = (int)(Math.random() * 20) + 1;

        Ascii.drawD20(roll);

        // Constitution is basically the character's bonus for resisting magic.
        // Every character has a constitution of 2.
        // If they roll a 10, adding 2 gives them 12.
        roll += player.constitution;

        System.out.println("Final roll: " + roll + "\n");

        // If they get 12 or higher, they get the good ending.
        // Otherwise, they get the bad ending.
        // Only one ending can happen because I used if and else.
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

        // Outside the if and else so this prints no matter which ending they get.
        System.out.println("\nWritten in the stars,\nremembered by the flowers.");
        System.out.println("\n       ♡ The End ♡");
        System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
    }

    // A method is basically a group of instructions I can reuse.
    // public means other classes can access it.
    // static means I don't need to create a Game object to use it.
    // void means it doesn't give me back a value.
    // String text is the sentence I'm giving to the method.
    public static void printDramaticText(String text) {

        // Wait 25 milliseconds between each letter.
        // 1000 milliseconds = 1 second.
        int delay = 25;

        // char stores one character, like 'A'.
        // String stores multiple characters, like "Fairy".
        // toCharArray() splits the word into individual characters.
        // Example: Fairy becomes F, a, i, r, y.
        // c holds whichever letter the loop is currently on.
        // The colon basically means "for each character in this array."
        // I use a for loop because I want to go through every letter.
        // A while loop could work too, but I'd need extra code to keep track.
        for (char c : text.toCharArray()) {

            // I use print instead of println because I want the letters
            // beside each other, not underneath each other.
            System.out.print(c);

            // try means attempt to run this code.
            // sleep pauses the program for 25 milliseconds.
            try {
                TimeUnit.MILLISECONDS.sleep(delay);

            // catch means what to do if something interrupts the pause.
            // e holds information about what went wrong.
            } catch (InterruptedException e) {

                // System.err prints an error message.
                // getMessage() tells me what the error was.
                System.err.println("Interrupted: " + e.getMessage());

                // Tells Java that the program's thread was interrupted.
                Thread.currentThread().interrupt();
            }
        }

        // Once all the letters are printed, move to the next line.
        System.out.println();
    }

    // This method picks a random creature.
    // int instead of void because I need it to give me back a number.
    // Empty parentheses because I don't need to give it any information.
    public static int generateMonster() {

        // r is just the name of my variable for the random roll.
        // This gives me a number from 1-6, like a six-sided dice.
        int r = (int)(Math.random() * 6) + 1;

        System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");

        // == checks if two numbers are equal.
        // I can't use = because that would change the number.
        // I don't use .equals() because r is an int, not a String.
        // || means OR, so r can be 1, 2, or 3.
        // 3 out of 6 possible rolls = 50% chance.
        if (r == 1 || r == 2 || r == 3) {
            System.out.println("    THE MUSHROOM SPRITES\n      Roll required: 8");
            System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");

            // return gives the number 8 back to where I called generateMonster().
            // This is how difficulty gets its value.
            // return also ends the method.
            return 8;
        }

        // 2 out of 6 possible rolls = about 33% chance.
        if (r == 4 || r == 5) {
            System.out.println("     THE ENCHANTED FOX\n      Roll required: 12");
            System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
            return 12;
        }

        // 1 out of 6 possible rolls = about 17% chance.
        if (r == 6) {
            System.out.println("    THE ANCIENT FAE QUEEN\n      Roll required: 18");
            System.out.println("⊹ ✧ ♡ ⋆ ✧ ⋆ ♡ ✧ ⊹");
            return 18;
        }

        // Java needs an int method to always have a number to return.
        // This is just a backup in case none of the conditions work.
        // It shouldn't actually happen because r can only be 1-6.
        return -1;
    }
}

// A class is basically a blueprint for making an object.
// My Player class holds all the character's information.
// I can keep it in Game.java because I didn't make this class public.
class Player {

    // These are the variables that belong to my character.
    // public means my Game class can access them.
    // String holds text.
    // int holds whole numbers.
    public String name;
    public String role;
    public int level;
    public int constitution;

    // This is my constructor.
    // A constructor sets up an object when I create it using new.
    // It has to have the same name as the class.
    // It doesn't have int, void, or any other return type.
    // The name and role inside the parentheses come from main.
    public Player(String name, String role) {

        // this means the object I'm currently creating.
        // this.name is the variable belonging to my character.
        // name is the information I received from main.
        // Basically, I'm saving the name inside my character.
        this.name = name;
        this.role = role;

        // I don't ask the player for these because everyone starts the same.
        this.level = 1;
        this.constitution = 2;
    }

    // This method displays the information I saved in my character.
    // void because I'm only printing things, not returning anything.
    // It's not static because it uses information from my Player object.
    // I don't need anything inside the parentheses because
    // the character already has all the information saved.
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