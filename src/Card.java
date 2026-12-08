public class Card
{
    private int rank;
    private String suit;

    //reprezentacja karty
    public Card(int rank, String suit)
    {
        this.rank = rank;
        this.suit = suit;
    }

    //odczytanie karty
    public int getRank()
    {
        return rank;
    }

    public String getSuit()
    {
        return suit;
    }

    //jeśli to nie liczba
    public String getRankName()
    {
        if (rank == 11)
        {
            return "Walet";
        }

        if (rank == 12)
        {
            return "Dama";
        }

        if (rank == 13)
        {
            return "Król";
        }

        if (rank == 14)
        {
            return "As";
        }

        return "" + rank;
    }

    public String getDescription()
    {
        return getRankName() + " " + suit;
    }
}
