import java.util.ArrayList;

public class Player
{
    private String playerName;
    private int playerPoints;
    private ArrayList<Card> playerHand;

    public Player(String playerName, int playerPoints)
    {
        this.playerName = playerName;
        this.playerPoints = playerPoints;

        playerHand = new ArrayList<Card>();
    }

    public String getPlayerName()
    {
        return playerName;
    }

    public int getPlayerPoints()
    {
        return playerPoints;
    }

    //przyjęcie kart
    public boolean receiveCard(Card card)
    {
        if (card != null && playerHand.size() < 2)
        {
            playerHand.add(card);

            return true;
        }

        return false;
    }

    //ilość kart
    public int getHandCount()
    {
        return playerHand.size();
    }

    //pobieranie kart
    public Card getCard(int cardIndex)
    {
        if (cardIndex >= 0 && cardIndex < playerHand.size())
        {
            return playerHand.get(cardIndex);
        }

        return null;
    }

    //zabieranie kart
    public void clearHand()
    {
        while (playerHand.size() > 0)
        {
            playerHand.remove(0);
        }
    }
}
