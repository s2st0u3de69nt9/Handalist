import java.util.ArrayList;

public class Player
{
    private String name;
    private int points;
    private ArrayList<Card> hand;

    public Player(String name, int points)
    {
        this.name = name;
        this.points = points;

        hand = new ArrayList<Card>();
    }

    public String getName()
    {
        return name;
    }

    public int getPoints()
    {
        return points;
    }

    //przyjęcie kart
    public boolean receiveCard(Card card)
    {
        if (card != null && hand.size() < 2)
        {
            hand.add(card);

            return true;
        }

        return false;
    }

    public int getCardCount()
    {
        return hand.size();
    }

    //pobieranie kart
    public Card getCard(int index)
    {
        if (index >= 0 && index < hand.size())
        {
            return hand.get(index);
        }

        return null;
    }

    //zabieranie kart
    public void clearHand()
    {
        while (hand.size() > 0)
        {
            hand.remove(0);
        }
    }
}
