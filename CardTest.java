import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class CardTest {
    public static void main(String[] args) {
        // Test card creation and methods
        Card card1 = new Card(1L, "Card 1", Rank.COMMON);
        Card card2 = new Card(2L, "Card 2", Rank.UNCOMMON);
        Card card3 = new Card(3L, "Card 3", Rank.RARE);
        Card card4 = new Card(2L, "Card 2", Rank.UNCOMMON);
        Card card5 = new Card(3L, "Card 5", Rank.RARE);

//        try {
//            Card cardNull = new Card(10L, null, Rank.COMMON);
//            Card cardInt = new Card(25, null, Rank.COMMON);
//            System.out.println("Null cards created");
//        } catch (IllegalArgumentException e) {
//            System.out.println("Cards not created because null value entered");
//        }


//        System.out.println("Card 1: " + card1);
//        System.out.println("Card 2: " + card2);
//        System.out.println("Card 3: " + card3);
//        System.out.println("Card 4: " + card4);
//        System.out.println("Card 5: " + card5);
//        System.out.println("Card Null: " + cardNull);

        assert card1.getId() == 1 : "Incorrect ID for Card 1";
        assert card2.getName().equals("Card 2") : "Incorrect name for Card 2";
        assert card3.getRank() == Rank.RARE : "Incorrect rank for Card 3";
        assert card4.getRank() == Rank.UNCOMMON : "Incorrect rank for Card 4";
        assert card5.getName().equals("Card 5") : "Incorrect name for Card 5";
//        assert cardNull.getName() == null : "Incorrect name for Card Null";

        assert card1.equals(card1) : "Card 1 should equal itself";
        assert !card1.equals(card2) : "Card 1 should not equal Card 2";
        assert card2.equals(card4) : "Card 2 should equal Card 4";
        assert !card3.equals(card5) : "Card 3 should not equal Card 5";

        assert card1.hashCode() == card1.hashCode() : "Hash codes of equal objects should be equal";
        assert card1.compareTo(card2) < 0 : "Card 1 should be less than Card 2";
        assert card2.hashCode() == card4.hashCode() : "Hash codes of equal objects should be equal";
        assert card3.hashCode() != card5.hashCode() : "Hash codes of unequal objects should be unequal";

        assert card5.compareTo(card3) > 0 : "Card 5 should be more than Card 3";
        assert card2.compareTo(card4) == 0 : "Card 2 should be equal to Card 4";
//        assert cardNull.compareTo(card1) == 0 : "Card 2 should be equal to Card 4";

        // Test HashSet behavior
        Set<Card> cardSet = new HashSet<>();
        cardSet.add(card1);
        cardSet.add(card2);
        cardSet.add(card1); // Should not be added again
        cardSet.add(card4); // should not be added because it is the same as card2
        assert cardSet.size() == 2 : "HashSet should contain only unique cards";

        // Test TreeSet behavior
        Set<Card> sortedCardSet = new TreeSet<>();
        sortedCardSet.add(card5);
        assert sortedCardSet.size() == 1 : "TreeSet should contain only unique cards (1)";
        sortedCardSet.add(card1);
        assert sortedCardSet.size() == 2 : "TreeSet should contain only unique cards (2)";
        sortedCardSet.add(card1);
        assert sortedCardSet.size() == 2 : "TreeSet should contain only unique cards (2)";
        sortedCardSet.add(card4);
        assert sortedCardSet.size() == 3 : "TreeSet should contain only unique cards (3)";
        sortedCardSet.add(card2);
        assert sortedCardSet.size() == 3: "TreeSet should contain only unique cards (3)";
        assert sortedCardSet.iterator().next().equals(card1) : "First element in TreeSet should be Card 1";

        System.out.println("\nSUCCESS\n");
    }
}
