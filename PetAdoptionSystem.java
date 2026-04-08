import java.util.*;

interface Vaccinatable {
    void showVaccinationStatus();
    void vaccinatePet();
}

class InvalidChoiceException extends Exception {
    InvalidChoiceException(String message) {
        super(message);
    }
}

class VaccinationThread extends Thread {
    private Pet pet;

    VaccinationThread(Pet pet) {
        this.pet = pet;
    }

    public void run() {
        try {
            System.out.println("Vaccinating " + pet.name + "... Please wait.");
            Thread.sleep(2000);
            pet.vaccinatePet();
            System.out.println(pet.name + " vaccination completed successfully!\n");
        } catch (InterruptedException e) {
            System.out.println("Vaccination interrupted for " + pet.name);
        }
    }
}

class Pet implements Vaccinatable {
    String name;
    int age;
    String breed;
    boolean vaccinated;

    Pet(String name, int age, String breed, boolean vaccinated) {
        this.name = name;
        this.age = age;
        this.breed = breed;
        this.vaccinated = vaccinated;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years");
        System.out.println("Breed: " + breed);
        System.out.println("Vaccinated: " + (vaccinated ? "Yes" : "No"));
    }

    public void showVaccinationStatus() {
        System.out.println(name + " is " + (vaccinated ? "vaccinated." : "not vaccinated yet."));
    }

    public void vaccinatePet() {
        vaccinated = true;
    }
}

class Dog extends Pet {
    boolean isTrained;

    Dog(String name, int age, String breed, boolean vaccinated, boolean isTrained) {
        super(name, age, breed, vaccinated);
        this.isTrained = isTrained;
    }

    @Override
    void displayDetails() {
        System.out.println("---- Dog Details ----");
        super.displayDetails();
        System.out.println("Trained: " + (isTrained ? "Yes" : "No"));
    }
}

class Cat extends Pet {
    boolean isIndoor;

    Cat(String name, int age, String breed, boolean vaccinated, boolean isIndoor) {
        super(name, age, breed, vaccinated);
        this.isIndoor = isIndoor;
    }

    @Override
    void displayDetails() {
        System.out.println("---- Cat Details ----");
        super.displayDetails();
        System.out.println("Indoor Cat: " + (isIndoor ? "Yes" : "No"));
    }
}

class Adopter {
    String adopterName;
    String contactNumber;

    Adopter(String adopterName, String contactNumber) {
        this.adopterName = adopterName;
        this.contactNumber = contactNumber;
    }

    void displayAdopterDetails() {
        System.out.println("Adopter Name: " + adopterName);
        System.out.println("Contact: " + contactNumber);
    }
}

class AdoptionRecord {
    Pet pet;
    Adopter adopter;

    AdoptionRecord(Pet pet, Adopter adopter) {
        this.pet = pet;
        this.adopter = adopter;
    }
}

class Shelter {
    ArrayList<Pet> availablePets = new ArrayList<>();
    ArrayList<AdoptionRecord> adoptedPets = new ArrayList<>();

    void addPet(Pet pet) {
        availablePets.add(pet);
        System.out.println(pet.name + " added to shelter.");
    }

    void showAvailablePets() {
        if (availablePets.isEmpty()) {
            System.out.println("No pets available for adoption.");
            return;
        }
        System.out.println("\n=== Pets Available for Adoption ===");
        for (int i = 0; i < availablePets.size(); i++) {
            System.out.println("\nPet ID: " + (i + 1));
            availablePets.get(i).displayDetails();
            System.out.println("----------------------------------");
        }
    }

    void adoptPet(int petId, Adopter adopter) throws InvalidChoiceException {
        if (petId <= 0 || petId > availablePets.size())
            throw new InvalidChoiceException("Invalid Pet ID. Please try again.");
        Pet adoptedPet = availablePets.remove(petId - 1);
        adoptedPets.add(new AdoptionRecord(adoptedPet, adopter));
        System.out.println("\nAdoption Successful!");
        System.out.println(adopter.adopterName + " adopted " + adoptedPet.name + ".");
        adopter.displayAdopterDetails();
        adoptedPet.showVaccinationStatus();
    }

    void showAdoptedPets() {
        if (adoptedPets.isEmpty()) {
            System.out.println("No pets have been adopted yet.");
            return;
        }
        System.out.println("\n=== Adopted Pets and Their Adopters ===");
        for (AdoptionRecord record : adoptedPets) {
            record.pet.displayDetails();
            System.out.println("Adopted By:");
            record.adopter.displayAdopterDetails();
            System.out.println("----------------------------------");
        }
    }

    void searchPet(String keyword) {
        boolean found = false;
        for (Pet p : availablePets) {
            if (p.name.equalsIgnoreCase(keyword) ||
                p.getClass().getSimpleName().equalsIgnoreCase(keyword)) {
                p.displayDetails();
                found = true;
            }
        }
        if (!found) System.out.println("No pets found matching: " + keyword);
    }

    void vaccinatePet(int petId) throws InvalidChoiceException {
        if (petId <= 0 || petId > availablePets.size())
            throw new InvalidChoiceException("Invalid Pet ID. Please try again.");
        Pet pet = availablePets.get(petId - 1);
        VaccinationThread thread = new VaccinationThread(pet);
        thread.start();
    }
}

public class PetAdoptionSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Shelter shelter = new Shelter();

        shelter.addPet(new Dog("Bruno", 3, "Labrador", true, true));
        shelter.addPet(new Cat("Misty", 2, "Persian", false, true));
        shelter.addPet(new Dog("Rocky", 4, "German Shepherd", false, false));

        while (true) {
            try {
                System.out.println("\n=== PET ADOPTION SYSTEM ===");
                System.out.println("1. View Available Pets");
                System.out.println("2. Adopt a Pet");
                System.out.println("3. Add New Pet");
                System.out.println("4. Search Pet");
                System.out.println("5. Vaccinate Pet");
                System.out.println("6. View Adopted Pets");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        shelter.showAvailablePets();
                        break;
                    case 2:
                        shelter.showAvailablePets();
                        System.out.print("\nEnter Pet ID to adopt: ");
                        int petId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter your name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter your contact number: ");
                        String contact = sc.nextLine();
                        shelter.adoptPet(petId, new Adopter(name, contact));
                        break;
                    case 3:
                        System.out.print("Enter type (Dog/Cat): ");
                        String type = sc.nextLine();
                        System.out.print("Enter pet name: ");
                        String pname = sc.nextLine();
                        System.out.print("Enter age: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter breed: ");
                        String breed = sc.nextLine();
                        if (type.equalsIgnoreCase("Dog")) {
                            System.out.print("Is trained? (true/false): ");
                            boolean trained = sc.nextBoolean();
                            shelter.addPet(new Dog(pname, age, breed, false, trained));
                        } else if (type.equalsIgnoreCase("Cat")) {
                            System.out.print("Is indoor cat? (true/false): ");
                            boolean indoor = sc.nextBoolean();
                            shelter.addPet(new Cat(pname, age, breed, false, indoor));
                        } else {
                            throw new InvalidChoiceException("Invalid pet type entered.");
                        }
                        break;
                    case 4:
                        System.out.print("Enter pet name or type to search: ");
                        String keyword = sc.nextLine();
                        shelter.searchPet(keyword);
                        break;
                    case 5:
                        shelter.showAvailablePets();
                        System.out.print("\nEnter Pet ID to vaccinate: ");
                        int vid = sc.nextInt();
                        shelter.vaccinatePet(vid);
                        break;
                    case 6:
                        shelter.showAdoptedPets();
                        break;
                    case 7:
                        System.out.println("Thank you for visiting the Pet Shelter.");
                        sc.close();
                        System.exit(0);
                    default:
                        throw new InvalidChoiceException("Invalid menu option. Please choose between 1-7.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input type. Please enter numbers where required.");
                sc.nextLine();
            } catch (InvalidChoiceException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }
}
