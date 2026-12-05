package Homework07;

import java.sql.Connection;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
            while(true) {
                System.out.println("================");
                System.out.println("Sakila Database");
                System.out.println("================");
                System.out.println("1. Customers name from a specific city");
                System.out.println("2. Customers total amount paid");
                System.out.println("3. Search films by actor's name");
                System.out.println("4. Search films by category");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();

                if (choice == 0) {
                    System.out.println("Bye!");
                    break;

                } else if (choice == 1) {
                    FindNames findNames = new FindNames();
                    System.out.print("Enter the city: ");
                    String city = scanner.next();
                    System.out.println("--------------");
                    findNames.getNames(city);

                } else if (choice == 2) {
                    GetTotalAmount getTotal = new GetTotalAmount();
                    System.out.print("Enter the first name of the customer: ");
                    String firstName = scanner.next();
                    System.out.print("Enter the last name of the customer: ");
                    String lastName = scanner.next();
                    System.out.println("--------------");
                    getTotal.getCustomerTotalAmount(firstName, lastName);

                } else if (choice == 3){
                    FilmsByActor fba = new FilmsByActor();
                    System.out.print("Enter the first name of the actor: ");
                    String firstName = scanner.next();
                    System.out.print("Enter the last name of the actor: ");
                    String lastName = scanner.next();
                    System.out.println("--------------");
                    fba.searchActor(firstName, lastName);

                } else if(choice == 4){
                    FilmsByCategory fbc = new FilmsByCategory();
                    System.out.print("Enter the category: ");
                    String category = scanner.next();
                    System.out.println("--------------");
                    fbc.getFilms(category);
                }
            }
            scanner.close();
    }
}
