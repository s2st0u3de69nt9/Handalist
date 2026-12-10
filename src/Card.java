public class Card
{
    private int cardRank;
    private String cardSuit;

    //utworzenie karty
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

    //opis karty
    public String getCardDescription()
    {
        return getRankValueName() + " " + cardSuit;
    }

    //ścieżka do obrazu karty
    public String getImagePath()
    {
        return "Cards/" + cardRank + "_" + cardSuit + ".png";
    }
}
