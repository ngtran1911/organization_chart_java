import java.util.Scanner;

public class Main {
    static Group topManagement;
    public static void main(String[] args) {
        showMenu();
    }
    public  static void showMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Organization management system");
            System.out.println("------------------------------");
            System.out.println();

            System.out.println("1. Create and print hard coded organization");
            System.out.println("2. Print organization, add person to it and finally print it");
            System.out.println("3. Print organization, remove person from it and finally print it");
            System.out.println("Q. Quit the application");
            System.out.println();

            System.out.print("Your choice: ");
            String userAns = sc.nextLine().toUpperCase();
            if(userAns.equals("Q")){
                break;
            }else if(userAns.equals("1")){
                createOrganization();
            } else if(userAns.equals("2")){
                addPerson();
            } else if (userAns.equals("3")){
                removePerson();
            }else{
                System.out.println();
                System.out.println("ERROR: Invalid input. Please enter 1, 2, 3, q or Q.");
            }
            System.out.println();
        }
    }
    public static void createOrganization(){
        topManagement = new Group(0,"Top Management", "Scrooge McDuck");
        Person secretary = new Person(1,"Grandma Duck", "secretary");
        topManagement.add(secretary);

        Group marketing = new Group(1, "Marketing", "Donald Duck");
        Person marWorker = new Person(2,"Gus Goose", null);
        marketing.add(marWorker);

        Group softwareDev = new Group(1, "Software Development", "Daisy Duck");


        Person dev1 = new Person(2,"Huey Duck", null);
        Person dev2 = new Person(2,"Dewey Duck", null);
        Person dev3 = new Person(2,"Louie Duck", null);
        softwareDev.add(dev3);
        softwareDev.add(dev2);
        softwareDev.add(dev1);

        Group customerSup = new Group(1, "Customer Support", "Gladstone Gander");
        Person worker1 = new Person(2,"Gyro Gearloose", null);
        Person worker2 = new Person(2,"Magica De Spell", null);
        Person worker3 = new Person(2,"Launchpad McQuack", null);
        customerSup.add(worker1);
        customerSup.add(worker2);
        customerSup.add(worker3);

        topManagement.add(marketing);
        topManagement.add(softwareDev);
        topManagement.add(customerSup);
        topManagement.print();
    }

    public static void addPerson() {
        try{
            if (topManagement == null) {
                System.out.println();
                throw new IllegalArgumentException("ERROR: Organization is not created yet. Create it first in step 1.");
            }
            topManagement.print();
            Scanner sc = new Scanner(System.in);
            System.out.print("Give unit name: ");
            String inputGroupName = sc.nextLine();
            System.out.print("Give person name: ");
            String inputPersonName = sc.nextLine();

            validateName(inputPersonName);
            Group found = topManagement.findGroup(inputGroupName);
            found.add(new Person(found.getLevel() + 1, inputPersonName, null));
            topManagement.print();
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

    public static void validateName(String userInputName){
        if (userInputName == null) {
            throw new IllegalArgumentException("ERROR: Invalid name. Please enter a valid name like John Smith.");
        } else {
            final String[] inputNameSplit = userInputName.split(" ");

            if (inputNameSplit.length != 2 ){
                throw new IllegalArgumentException("ERROR: Invalid name. Please enter a valid name like John Smith.");
            }
            for (String word : inputNameSplit){
                final char firstChar = word.charAt(0);

                boolean isUppercase = Character.isUpperCase(firstChar);
                boolean isValidLength = word.length() >= 2;


                if (!isValidLength || !isUppercase) {
                    throw new IllegalArgumentException("ERROR: Invalid name. Please enter a valid name like John Smith.");
                }
                for (int i = 1; i < word.length(); i++) {
                    char lowercaseCheckPart = word.charAt(i);
                    if (!Character.isLowerCase(lowercaseCheckPart)){
                        throw new IllegalArgumentException("ERROR: Invalid name. Please enter a valid name like John Smith.");
                    }
                }
            }
        }
    }

    public static void removePerson() {
        try{
            if (topManagement == null) {
                throw new IllegalArgumentException("ERROR: Organization is not created yet. Create it first in step 1.");
            }
            topManagement.print();
            System.out.println();
            Scanner sc = new Scanner(System.in);
            System.out.print("Give person name: ");
            String insertName = sc.nextLine();
            validateName(insertName);
            topManagement.removePerson(insertName);
            topManagement.print();
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}