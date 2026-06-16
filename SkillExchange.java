import java.util.ArrayList;
import java.util.Scanner;

class User {
    String name;
    int age;
    String skill;
    String wantToLearn;

    User(String name, int age, String skill, String wantToLearn) {
        this.name = name;
        this.age = age;
        this.skill = skill;
        this.wantToLearn = wantToLearn;
    }
}

public class SkillExchange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<User> users = new ArrayList<>();

        while (true) {
            System.out.println("\n===== Skill Exchange Platform =====");
            System.out.println("1. Add User");
            System.out.println("2. View Users");
            System.out.println("3. Search by Skill");
            System.out.println("4. Find Matches");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter skill you have: ");
                    String skill = sc.nextLine();

                    System.out.print("Enter skill you want to learn: ");
                    String wantToLearn = sc.nextLine();

                    users.add(new User(name, age, skill, wantToLearn));
                    System.out.println("User added successfully!");
                    break;

                case 2:
                    if (users.isEmpty()) {
                        System.out.println("No users found!");
                    } else {
                        System.out.println("\n===== All Users =====");
                        for (int i = 0; i < users.size(); i++) {
                            User u = users.get(i);
                            System.out.println("User " + (i + 1) + ":");
                            System.out.println("  Name       : " + u.name);
                            System.out.println("  Age        : " + u.age);
                            System.out.println("  Skill      : " + u.skill);
                            System.out.println("  Wants Learn: " + u.wantToLearn);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter skill to search: ");
                    String searchSkill = sc.nextLine();
                    boolean found = false;

                    System.out.println("\n===== Search Results =====");
                    for (User u : users) {
                        if (u.skill.equalsIgnoreCase(searchSkill)) {
                            System.out.println("Name: " + u.name + " | Age: " + u.age + " | Skill: " + u.skill);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("No user found with skill: " + searchSkill);
                    }
                    break;

                case 4:
                    System.out.print("Enter your skill to find matches: ");
                    String mySkill = sc.nextLine();
                    boolean matchFound = false;

                    System.out.println("\n===== Match Results =====");
                    for (User u : users) {
                        if (u.wantToLearn.equalsIgnoreCase(mySkill)) {
                            System.out.println("Name: " + u.name + " | Has: " + u.skill + " | Wants: " + u.wantToLearn);
                            matchFound = true;
                        }
                    }
                    if (!matchFound) {
                        System.out.println("No matches found for skill: " + mySkill);
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice! Enter 1-5.");
            }
        }
    }
}