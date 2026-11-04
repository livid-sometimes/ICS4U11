package thegame;

import java.util.ArrayList;
import java.util.Random;

public class Pet {

    public enum SPECIES {
        DRAGON, SLIME, GOBLIN, DEMON;

        public static SPECIES RANDOM_SPECIE() {
            Random r = new Random();
            return values()[r.nextInt(values().length)];
        }
    }

    private String name;
    private SPECIES species;

    private int hunger;
    private int happiness;
    private int energy;
    private int age;

    private boolean ranAway;

    private String currentFace;
    private String currentMood;

    private static int PET_COUNT;
    public static final int MAX_STAT = 100;

    private static final String[] EATING_PROMPTS = {
         " munches delightfully!",
         " seems like they enjoyed that meal!"
    };

    public Pet(String name, SPECIES species) {
        this.name = name;
        this.species = species;

        hunger = clamp(50);
        happiness = clamp(50);
        energy = clamp(50);
        age = clamp(0);

        PET_COUNT++;
        updateMood();
    }

    public Pet(String name, SPECIES species, int hunger, int happiness, int energy){
        this.name = name;
        this.species = species;

        this.hunger = clamp(hunger);
        this.happiness = clamp(happiness);
        this.energy = clamp(energy);

        age = clamp(0);

        PET_COUNT++;
        updateMood();
    }

    public static Pet randomPet(String name) {
        Random r = new Random();

        SPECIES species = SPECIES.RANDOM_SPECIE();

        int tempHunger = r.nextInt(29, 70) + 1;
        int tempHappiness = r.nextInt(29, 70) + 1;
        int tempEnergy = r.nextInt(29, 70) + 1;

        return new Pet(name, species, tempHunger, tempHappiness, tempEnergy);
    }


    // == Helpers == //

    private static int clamp(int value){
        if (value > MAX_STAT) {
            return MAX_STAT; // default to 100 if otherwise.
        }

        if (value < 0) {
            return 0; // default to 0 if otherwise.
        }


        return value; // if nothing's wrong
    }

    public void setName(String newName){
        // first check if there is spaces.
        for (int i = 0; i < newName.length(); i++) {
            if (newName.charAt(i) == ' '){
                return; // don't accept the new name, keep the old name.
                // or when getting a new pet, try again.
            }
        }

        // then check the length, names less than 3 don't exist.
        if (newName.length() < 3) { return; }

        // then fix it up //
        name = newName.substring(0, 1).toUpperCase() + newName.substring(1);
    }

    // == Class Methods == //
    public static int getPetCount(){
        return PET_COUNT;
    }

    public static Pet healthiest(ArrayList<Pet> pets){
        Pet healthiestPet = null;

        for (int i = 0; i < pets.size(); i++) {
            Pet currentPet = pets.get(i);
            // do a default case
            if (healthiestPet == null && !currentPet.ranAway) {
                healthiestPet = currentPet;
            } else if (currentPet.getWellbeing() > healthiestPet.getWellbeing() && !currentPet.ranAway){
                healthiestPet = currentPet;
            }
        }

        return healthiestPet;
    }

    // == Instance Methods == //
    public void feed() {
        if (ranAway){ return; }

        hunger = clamp(hunger - 25);
        energy = clamp(energy + 5);
    }

    public void play() {
        if (ranAway){ return; }
        if (energy < 15) {} // TODO: logic here later.

        happiness = clamp(happiness + 20);
        energy = clamp(energy - 15);
        hunger = clamp(hunger + 10);
    }

    public void sleep() {
        if (ranAway){ return; }

        energy = clamp(energy + 35);
        hunger = clamp(hunger + 10);
    }

    public void passTime(){
        if (ranAway){ return; }

        age = clamp(age + 1);
        hunger = clamp(hunger + 10);

        happiness = clamp(happiness - 8);
        energy = clamp(energy - 5);

        updateMood();

        // then check if the pet ran away //
        if (hunger == MAX_STAT || happiness == 0){
            ranAway = true;
            System.out.println(name + " got fed up and ran away!");
            updateMood();
        }
    }

    // NOTE: these are technically getters, but these are special.

    // used on startup usually. //
    public void updateMood() {
        currentMood = "Okay";

        if (ranAway){
            currentFace = "( . . . )";
            currentMood = "Gone";
        } else if (energy < 20){
            currentFace = "(u_u)";
            currentMood = "Sleepy...";
        }else if (hunger > 70 || happiness < 30) {
            currentFace = "(>_<)";
            currentMood = "Grumpy...";
        }else if (happiness > 70) {
            currentFace = "(^_^)";
            currentMood = "Happy!";
        } else {
            currentFace = "(-_-)";
        }
    }

    public String getMood(){
        return currentMood;
    }

    public int getWellbeing(){
        return happiness + energy + (100 - hunger);
    }

    public void checkRunAway(){
        if (ranAway){
            System.out.println(name + " has ran away...");
        } else {
            System.out.println(name + " is still here, take care good care of them.");
        }
    }


    public boolean equals(Object otherObj){
        if (otherObj == null && !(otherObj instanceof Pet)){ return false; }

        Pet otherPet = (Pet) otherObj;

        if (otherPet.species.equals(species) && otherPet.getHunger() == hunger && otherPet.getHappiness() == happiness
        && otherPet.getEnergy() == energy){ return true; }

        return false;
    }

    public int compareTo(Pet otherPet){
        if (otherPet == null){ return -1; }

        if (otherPet.getWellbeing() > this.getWellbeing()){ return -1; }
        if (otherPet.getWellbeing() < this.getWellbeing()){ return 1; }

        return 0;
    }

    @Override
    public String toString() {
        String toReturn =  currentFace + " " + name + " the " + species + ", Age: " + age +
                "\n Hunger: " + hunger + "\n" +
                " Happiness: " + happiness + "\n" +
                " Energy: " + energy + "\n" +
                " Mood: " + currentMood;


        return toReturn;
    }



    // == Getters == //

    public String getName(){ return name; }
    public SPECIES getSpecies(){ return species; }
    public int getHunger(){ return hunger; }
    public int getHappiness(){ return happiness; }
    public int getEnergy(){ return energy; }
    public int getAge(){ return age; }
    public boolean getRanAway(){ return ranAway; }

}
