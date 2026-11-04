package thegame;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import static thegame.Pet.SPECIES;

public class PetSimulator {
    public static void main(String[] args) {

        final int MAX_TURNS = 10;
        int currentTurn = 0;

        Pet pet1 = new Pet("livid", SPECIES.DRAGON);
        Pet pet2 = new Pet("Yatagrasu", SPECIES.DRAGON, 0, 100, 100);
        Pet pet3 = Pet.randomPet("loopy");

        ArrayList<Pet> pets = new ArrayList<>();

        pets.add(pet1);
        pets.add(pet2);
        pets.add(pet3);

        while (currentTurn < MAX_TURNS) {
            currentTurn++;

            // == temp variables == //
            boolean doneTurn = false;

            int actionChoice = 0;
            int petChoice = 0;

            int amountRan = 0;


            Scanner s = new Scanner(System.in);

            // == display the pets == //
            System.out.println("==============================================================================================");
            for (int i = 0; i < pets.size(); i++) {
                System.out.println(pets.get(i));
                System.out.println("==============================================================================================");
            }

            while (!doneTurn) {
                System.out.println("Hello, " + System.getProperty("user.name") + " what's the plan for turn " + currentTurn + "?");
                System.out.println("==============================================================================================");

                System.out.println("1. Feed");
                System.out.println("2. Play");
                System.out.println("3. Sleep");
                System.out.println("4. Rename");

                try {
                    actionChoice = s.nextInt();

                    System.out.println("==============================================================================================");
                    System.out.println("Who's the choice today?");
                    System.out.println("==============================================================================================");

                    for (int i = 0; i < pets.size(); i++) {
                        System.out.println(i + 1 + ". " + pets.get(i).getName());
                    }

                    petChoice = s.nextInt();

                    Pet selectedPet = pets.get(petChoice - 1);

                    switch (actionChoice) {
                        case 1 -> {
                            selectedPet.feed();
                            doneTurn = true;
                        }
                        case 2 -> {
                            selectedPet.play();
                            doneTurn = true;
                        }
                        case 3 -> {
                            selectedPet.sleep();
                            doneTurn = true;
                        }
                        case 4 -> {
                            System.out.println("WIP");
                            doneTurn = true;
                        }
                        default -> System.out.println("Invalid choice");
                    }

                } catch (InputMismatchException e) {
                    System.out.println("AN ERROR HAS OCCURRED WHEN TRYING TO READ YOUR INPUT, TRY AGAIN...");
                    s.nextLine();
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("INVALID OPTION FOR YOUR PETS... TRY AGAIN.");
                    s.nextLine();
                }


                for (int i = 0; i < pets.size(); i++) {
                    pets.get(i).passTime();
                }

                // then check if everyone has ran away //
                for (int i = 0; i < pets.size(); i++) {
                    if (pets.get(i).getRanAway()) {
                        amountRan++;
                    }
                }

                if (amountRan == pets.size()) { currentTurn = MAX_TURNS; }
            }


        }
    }
}
