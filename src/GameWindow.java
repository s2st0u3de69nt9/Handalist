import javax.swing.*;
import java.awt.*;

public class GameWindow extends JFrame
{
    //przełączanie ekranów
    private CardLayout layout;
    //przechowanie ekranów
    private JPanel screens;

    public GameWindow()
    {
        super("The Handalist");

        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        layout = new CardLayout();

        screens = new JPanel();
        screens.setLayout(layout);

        //tworzenie ekranów aplikacji
        Menu menu = new Menu(this);
        GameItself game = new GameItself(this);
        SettingsPanel settings = new SettingsPanel(this);

        //Czy Pełny ekran?
        if (settings.isFullscreen() == true)
        {
            setUndecorated(true);

            //aktualna wartość ekranu
            Dimension d = Toolkit.getDefaultToolkit().getScreenSize();

            setSize(d.width, d.height);
            setLocation(0, 0);
        }
        else
        {
            setSize(1280, 720);
            setLocation(100, 50);
        }

        //nazwy ekranów
        screens.add(menu, "menu");
        screens.add(game, "game");
        screens.add(settings, "settings");

        add(screens);
    }

    //menu główne
    public void showMenu()
    {
        layout.show(screens, "menu");
    }

    //gra
    public void showGame()
    {
        layout.show(screens, "game");
    }

    //ustawienia
    public void showSettings()
    {
        layout.show(screens, "settings");
    }
}
