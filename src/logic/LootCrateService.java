package logic;

import dal.LootCrateRepository;
import dal.PlayerRepository;
import exceptions.*;
import models.LootCrate;
import models.Player;

/**
 * LootCrateService er spil-logikken.
 * Den:
 *  - opretter spillere
 *  - tilføjer credits
 *  - åbner crates (og tjekker om der er nok credits)
 */
public class LootCrateService {

    private final PlayerRepository playerRepository;
    private final LootCrateRepository lootCrateRepository;

    public LootCrateService(PlayerRepository playerRepository,
                            LootCrateRepository lootCrateRepository) {
        this.playerRepository = playerRepository;
        this.lootCrateRepository = lootCrateRepository;
    }

    public void createPlayer(String username, int startCredits) {
        if (startCredits < 0) {
            throw new NegativeAmountException("Startcredits kan ikke være negativ");
        }

        Player player = new Player(username, startCredits);
        playerRepository.addPlayer(player);
    }

    public void addCreditsToPlayer(String username, int amount)
            throws PlayerNotFoundException {

        if (amount < 0) {
            throw new NegativeAmountException("Du kan ikke tilføje negative credits");
        }

        Player player = playerRepository.findByUsername(username);
        int newCredits = player.getCredits() + amount;
        player.setCredits(newCredits);
        playerRepository.updatePlayerCredits(username, newCredits);
    }

    public void openCrateForPlayer(String username, String crateId)
            throws PlayerNotFoundException, LootCrateNotFoundException, NotEnoughCreditsException {

        Player player = playerRepository.findByUsername(username);
        LootCrate crate = lootCrateRepository.findById(crateId);

        if (player.getCredits() < crate.getPrice()) {
            throw new NotEnoughCreditsException(
                    "Ikke nok credits. Crate koster " + crate.getPrice()
            );
        }

        int newCredits = player.getCredits() - crate.getPrice();
        player.setCredits(newCredits);
        playerRepository.updatePlayerCredits(username, newCredits);
    }

    public Player getPlayer(String username) throws PlayerNotFoundException {
        return playerRepository.findByUsername(username);
    }
}
