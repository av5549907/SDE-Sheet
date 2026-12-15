package idfc;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class HighestValueOnCard {
    public static void main(String[] args) {
        List<String> cards= Arrays.asList( "3-H", "10-S", "A-D", "K-C", "7-H");
        String value=  cards.stream().max(Comparator.comparingInt(card->getValue(card.split("-")[0]))).orElse(null);
        System.out.println(value);
    }

    public static int getValue(String rank){
        switch (rank) {
            case "J": return 11;
            case "Q": return 12;
            case "K": return 13;
            case "A": return 14;
            default: return Integer.parseInt(rank);
        }
    }
}
