import java.util.ArrayList;
import java.util.Random;

public class Deck
{
    private ArrayList<Card> cards;
    private Random random = new Random();

    public Deck()
    {
        cards = new ArrayList<Card>();

        String[] suits = {"kier", "karo", "trefl", "pik"};

        //wszystkie kombinacje kart w talii
        for (int i = 0; i < 4; i++)
        {
            for (int rank = 2; rank <= 14; rank++)
            {
                cards.add(new Card(rank, suits[i]));
            }
        }
    }

    public int getCardCount()
    {
        return cards.size();
    }

    //rozdanie kart
    public Card drawCard()
    {
        if (cards.size() == 0)
        {
            return null;
        }

        Card card = cards.get(0);

        cards.remove(0);

        return card;
    }

    //przetasowanie
    public void cut(int count)
    {
        if (count > 0 && count < cards.size())
        {
            for (int i = 0; i < count; i++)
            {
                Card card = cards.get(0);

                cards.remove(0);

                cards.add(card);
            }
        }
    }

    //wymieszanie
    public void shuffle()
    {
        ArrayList<Card> shuffledCards = new ArrayList<Card>();

        while (cards.size() > 0)
        {
            int index = random.nextInt(cards.size());

            Card card = cards.get(index);

            cards.remove(index);

            shuffledCards.add(card);
        }

        cards = shuffledCards;
    }

    public void printDeck()
    {
        for (int i = 0; i < cards.size(); i++)
        {
            System.out.println((i + 1) + ". " + cards.get(i).getCardDescription());
        }
    }
}

