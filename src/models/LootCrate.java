package models;

/**
 * LootCrate svarer til én række i tabellen 'lootcrates'.
 * Den har et id og en pris i credits.
 */
public class LootCrate {

    private String id;
    private int price;

    public LootCrate(String id, int price) {
        this.id = id;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public int getPrice() {
        return price;
    }
}
