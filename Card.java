import java.util.Objects;

public class Card implements Comparable<Card>{

    private Long id;
    private String name;
    private Rank rank;
    private Long price;

    public Card(Long id, String name, Rank rank, Long price) {
        // Will not allow any corrupted Cards
        if (id == null || name == null || rank == null || price == null) {
            throw new IllegalArgumentException("ID, name, or rank must not be null.");
        }

        this.id = id;
        this.name = name;
        this.rank = rank;
        this.price = price;
    }

    // Default price for cards is 0 when not specified
    public Card(Long id, String name, Rank rank) {
        this(id, name, rank, 0L);
    }

    // In case integer values are given
    public Card(Integer id, String name, Rank rank, Long price) {
        this((long) id, name, rank, price);
    }

    public Card(Integer id, String name, Rank rank) {
        this((long) id, name, rank);
    }

    @Override
    public String toString() {
        return ("ID: " + id + " | Name: " + name + " | Rank: " + rank + " | Price: " + price);
    }

    @Override
    public int hashCode() {
        int result = 7;
        result = 31 * result + id.hashCode();
        result = 31 * result + name.hashCode();
        result = 31 * result + rank.ordinal();
        /* ordinal values:
        *   COMMON = 0
        * UNCOMMON = 1
        *     RARE = 2
        *   UNIQUE = 3
        */

        return result;
    }

    @Override
    public boolean equals(Object otherObject) {
        // The other Object is either null or not even the same Object type
        if (otherObject == null || getClass() != otherObject.getClass()) {
            return false;
        }

        // Comparing the object to itself.
        if (this == otherObject) {
            return true;
        }

        // Checking if the id, name and rank match
        Card otherCard = (Card) otherObject;
        return (this.id.equals(otherCard.id)
                && this.name.equals(otherCard.name)
                && this.rank == otherCard.rank);
    }

    @Override
    public int compareTo(Card otherCard) {
        int comparison = this.rank.compareTo(otherCard.rank);
        if (comparison != 0) {
            return comparison;
        }

        comparison = this.name.compareTo(otherCard.name);
        if (comparison != 0) {
            return comparison;
        }

        return this.id.compareTo(otherCard.id);

    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public Rank getRank() {
        return this.rank;
    }

    public Long getPrice() {
        return this.price;
    }
}
