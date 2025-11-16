package cli;

import dal.LootCrateRepository;
import dal.PlayerRepository;
import exceptions.*;
import logic.LootCrateService;
import models.Player;

import java.util.Scanner;

/**
 * LootCrateCliApp er vores brugergrænseflade.
 * Den:
 *  - viser en menu
 *  - læser input med Scanner
 *  - kalder LootCrateService
 *  - fanger exceptions og viser beskeder
 */
public class LootCrateCliApp {

    public static void main(String[] args) {

        // i første version ligger databasekonfigurationen her
        String url = "jdbc:mysql://localhost:3306/lootcrate_db";
        String user = "root";
        String password = "root";

        PlayerRepository playerRepository = new PlayerRepository(url, user, password);
        LootCrateRepository lootCrateRepository = new LootCrateRepository(url, user, password);

        LootCrateService service = new LootCrateService(playerRepository, lootCrateRepository);

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                printMenu();
                String choice = scanner.nextLine();

                switch (choice) {
                    case "1":
                        handleCreatePlayer(scanner, service);
                        break;
                    case "2":
                        handleAddCredits(scanner, service);
                        break;
                    case "3":
                        handleOpenCrate(scanner, service);
                        break;
                    case "4":
                        handleShowPlayer(scanner, service);
                        break;
                    case "0":
                        running = false;
                        System.out.println("Farvel");
                        break;
                    default:
                        System.out.println("Ukendt valg, prøv igen");
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("==== LootCrate menu ====");
        System.out.println("1. Opret spiller");
        System.out.println("2. Tilføj credits til spiller");
        System.out.println("3. Åbn crate for spiller");
        System.out.println("4. Vis spiller");
        System.out.println("0. Afslut");
        System.out.print("Vælg: ");
    }

    private static void handleCreatePlayer(Scanner scanner, LootCrateService service) {
        System.out.print("Brugernavn: ");
        String username = scanner.nextLine();

        System.out.print("Startcredits: ");
        String creditsInput = scanner.nextLine();

        try {
            int startCredits = Integer.parseInt(creditsInput);
            service.createPlayer(username, startCredits);
            System.out.println("Spiller oprettet");
        } catch (NumberFormatException e) {
            System.out.println("Du skal skrive et helt tal for credits");
        } catch (NegativeAmountException e) {
            System.out.println("Fejl: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Uventet fejl: " + e.getMessage());
        }
    }

    private static void handleAddCredits(Scanner scanner, LootCrateService service) {
        System.out.print("Brugernavn: ");
        String username = scanner.nextLine();

        System.out.print("Beløb: ");
        String amountInput = scanner.nextLine();

        try {
            int amount = Integer.parseInt(amountInput);
            service.addCreditsToPlayer(username, amount);
            System.out.println("Credits tilføjet");
        } catch (NumberFormatException e) {
            System.out.println("Du skal skrive et helt tal for beløb");
        } catch (PlayerNotFoundException e) {
            System.out.println("Fejl: " + e.getMessage());
        } catch (NegativeAmountException e) {
            System.out.println("Fejl: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Uventet fejl: " + e.getMessage());
        }
    }

    private static void handleOpenCrate(Scanner scanner, LootCrateService service) {
        System.out.print("Brugernavn: ");
        String username = scanner.nextLine();

        System.out.print("Crate id: ");
        String crateId = scanner.nextLine();

        try {
            service.openCrateForPlayer(username, crateId);
            System.out.println("Crate åbnet");
        } catch (PlayerNotFoundException | LootCrateNotFoundException | NotEnoughCreditsException e) {
            System.out.println("Fejl: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Uventet fejl: " + e.getMessage());
        }
    }

    private static void handleShowPlayer(Scanner scanner, LootCrateService service) {
        System.out.print("Brugernavn: ");
        String username = scanner.nextLine();

        try {
            Player player = service.getPlayer(username);
            System.out.println(player);
        } catch (PlayerNotFoundException e) {
            System.out.println("Fejl: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Uventet fejl: " + e.getMessage());
        }
    }
}
