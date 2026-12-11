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

        Scanner s = new Scanner(System.in);

        while (currentTurn < MAX_TURNS) {
            currentTurn++;

            // == temp variables == //
            boolean doneTurn = false;

            int actionChoice = 0;
            int petChoice = 0;

            int amountRan = 0;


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

                    if (actionChoice < 1 || actionChoice > 4) {
                        System.out.println("INVALID ACTION... TRY AGAIN.");
                        continue;
                    }

                    System.out.println("==============================================================================================");
                    System.out.println("Who's the choice today?");
                    System.out.println("==============================================================================================");

                    for (int i = 0; i < pets.size(); i++) {
                        System.out.println(i + 1 + ". " + pets.get(i).getName());
                    }

                    petChoice = s.nextInt();

                    Pet selectedPet = pets.get(petChoice - 1);

                    // check if the selected pet has run away.
                    if (selectedPet.getRanAway()) {
                        System.out.println(selectedPet.getName() + " isn't here anymore.");
                        continue;
                    }

                    switch (actionChoice) {
                        case 1 -> {
                            System.out.println(selectedPet.feed());
                            doneTurn = true;
                        }
                        case 2 -> {
                            System.out.println(selectedPet.play());
                            doneTurn = true;
                        }
                        case 3 -> {
                            System.out.println(selectedPet.sleep());
                            doneTurn = true;
                        }
                        case 4 -> {
                            s.nextLine();

                            System.out.println("What should their new name be?");

                            String oldName = selectedPet.getName();
                            String newName = s.nextLine();

                            selectedPet.setName(newName);

                            if (oldName.equals(selectedPet.getName())) {
                                System.out.println("Their name remains " + oldName + ".");
                            } else {
                                System.out.println(oldName + " has been renamed to " + selectedPet.getName() + "!");
                            }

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
            }


            // == pass time after the turn is complete == //

            for (int i = 0; i < pets.size(); i++) {
                pets.get(i).passTime();
            }

            // then check if everyone has run away //
            for (int i = 0; i < pets.size(); i++) {
                if (pets.get(i).getRanAway()) {
                    amountRan++;
                }
            }

            if (amountRan == pets.size()) {
                System.out.println("All of your pets have run away...");
                break;
            }
        }


        // == End of Game == //

        System.out.println("==============================================================================================");
        System.out.println("GAME OVER!");
        System.out.println("==============================================================================================");


        // == rank the pets == //

        sortPets(pets);

        System.out.println("FINAL RANKINGS:");

        for (int i = 0; i < pets.size(); i++) {
            Pet currentPet = pets.get(i);

            System.out.println(i + 1 + ". " + currentPet.getName() + " | Wellbeing: " + currentPet.getWellbeing() + " | Mood: " + currentPet.getMood());
        }


        // == announce the winner == //

        System.out.println("==============================================================================================");

        Pet winner = Pet.healthiest(pets);

        if (winner == null) {
            System.out.println("There is no winner, all pets have run away.");
        } else {
            System.out.println("The winner is " + winner.getName() + "!");
            System.out.println(winner);
        }

        System.out.println("Total pets created: " + Pet.getPetCount());


        // == equals() == //

        System.out.println("==============================================================================================");
        System.out.println("TESTING EQUALS():");

        Pet testPet1 = new Pet("TestOne", SPECIES.DRAGON, 50, 50, 50);
        Pet testPet2 = new Pet("TestTwo", SPECIES.DRAGON, 50, 50, 50);
        Pet testPet3 = new Pet("TestThree", SPECIES.SLIME, 50, 50, 50);

        System.out.println("Matching pets: " + testPet1.equals(testPet2));
        System.out.println("Different pets: " + testPet1.equals(testPet3));

        s.close();
    }


    // == Class Methods == //

    public static void sortPets(ArrayList<Pet> pets) {

        // bubble sort, from the highest wellbeing to lowest.
        for (int i = 0; i < pets.size() - 1; i++) {
            for (int j = 0; j < pets.size() - 1 - i; j++) {

                Pet currentPet = pets.get(j);
                Pet nextPet = pets.get(j + 1);

                if (currentPet.compareTo(nextPet) < 0) {
                    pets.set(j, nextPet);
                    pets.set(j + 1, currentPet);
                }
            }
        }
    }
}