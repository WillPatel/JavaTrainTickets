import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Create a Scanner object
        System.out.println("Please input your username below (Case sensitive)");
        String username = input.nextLine();

        System.out.println("Please input your password below (Case sensitive)");
        String password = input.nextLine();

        if (username.equals(Credentials.correctUsername) && password.equals(Credentials.correctPassword)) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid username or password.");
            System.exit(0);
        }

        String[] destination = {"Oshkosh", "Madison", "Stevens point"};
        String destinationOptions = String.join(", ", destination);

        String[] departureLocation = {"Oshkosh", "Madison", "Stevens point"};
        String departureOptions = String.join(", ", departureLocation);

        String[] train = {"advance empire state express", "american express", "boston express"};
        String trainOptions = String.join(", ", train);

        String[] time = {
                "00:00", "1:00", "2:00", "3:00", "4:00", "5:00", "6:00", "7:00",
                "8:00", "9:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00",
                "16:00", "17:00", "18:00", "19:00", "20:00", "21:00", "22:00", "23:00"
        };
        String timeOptions = String.join(", ", time);

        String userDestination = "";
        while (true) {
            System.out.println("Where would you like to go? Your options are " + destinationOptions);
            userDestination = input.nextLine().toLowerCase();
            if (destinationOptions.toLowerCase().contains(userDestination)) {
                break;
            } else {
                System.out.println("Please input a valid destination");
            }
        }

        String userDepartureLocation = "";
        while (true) {
            System.out.println("Where are you departing from? Your options are " + departureOptions);
            userDepartureLocation = input.nextLine().toLowerCase();

            if (!departureOptions.toLowerCase().contains(userDepartureLocation)) {
                System.out.println("Please input a valid departure location");
            } else if (userDestination.equals(userDepartureLocation)) {
                System.out.println("Please input a departure location different from your destination");
            } else {
                break; // valid and not the same as destination
            }
        }

        String userTime = "";
        while (true) {
            System.out.println("What time do you want to leave? Your options are " + timeOptions);
            userTime = input.nextLine();
            if (timeOptions.contains(userTime)) {
                break;
            } else {
                System.out.println("Please input a valid time");
            }
        }

        String userTrain = "";
        while (true) {
            System.out.println("Which train do you want to take? Your options are " + trainOptions);
            userTrain = input.nextLine().toLowerCase();
            if (trainOptions.toLowerCase().contains(userTrain)) {
                break;
            } else {
                System.out.println("Please input a valid train");
            }
        }

        int ticketPrice = TicketCalculator.calculate(userDestination, userDepartureLocation, userTrain, userTime);

        System.out.println("Thank you, your fare is $" + ticketPrice);

    }

}