import java.util.ArrayList;
import java.util.Random;

public class Deck
{
    private ArrayList<Card> cardDeck;
    private Random random = new Random();

    public Deck()
    {
        cardDeck = new ArrayList<Card>();

        String[] cardSuits = {"kier", "karo", "trefl", "pik"};

        //wszystkie kombinacje kart w talii
        for (int i = 0; i < 4; i++)
        {
            for (int cardRank = 2; cardRank <= 14; cardRank++)
            {
                cardDeck.add(new Card(cardRank, cardSuits[i]));
            }
        }
    }

    public int getDeckCount()
    {
        return cardDeck.size();
    }

    //wzięcie pierwszej karty
    public Card draw()
    {
        if (cardDeck.size() == 0)
        {
            return null;
        }

        Card card = cardDeck.get(0);

        cardDeck.remove(0);

        return card;
    }

    //przełożenie
    public void cut(int cutCount)
    {
        if (cutCount > 0 && cutCount < cardDeck.size())
        {
            for (int i = 0; i < cutCount; i++)
            {
                Card card = cardDeck.get(0);

                cardDeck.remove(0);

                cardDeck.add(card);
            }
        }
    }

    //wymieszanie
    public void shuffle()
    {
        ArrayList<Card> shuffledCards = new ArrayList<Card>();

        while (cardDeck.size() > 0)
        {
            //losowanie indeksu karty z pozostałej talii
            int randomSelectedCard = random.nextInt(cardDeck.size());

            Card card = cardDeck.get(randomSelectedCard);

            cardDeck.remove(randomSelectedCard);

            shuffledCards.add(card);
        }

        //talia zostaje przetasowana
        cardDeck = shuffledCards;
    }
}
