public class Card
{
    private int cardRank;
    private String cardSuit;

    //reprezentacja karty
    public Card(int cardRank, String cardSuit)
    {
        this.cardRank = cardRank;
        this.cardSuit = cardSuit;
    }

    //odczytanie karty
    public int getRank()
    {
        return cardRank;
    }

    public String getSuit()
    {
        return cardSuit;
    }

    //jeśli to nie liczba
    public String getRankValueName()
    {
        if (cardRank == 11)
        {
            return "Walet";
        }

        if (cardRank == 12)
        {
            return "Dama";
        }

        if (cardRank == 13)
        {
            return "Król";
        }

        if (cardRank == 14)
        {
            return "As";
        }

        return "" + cardRank;
    }

    public String getCardDescription()
    {
        return getRankValueName() + " " + cardSuit;
    }

    public String getImagePath()
    {
        return "Cards/" + cardRank + "_" + cardSuit + ".png";
    }
}
