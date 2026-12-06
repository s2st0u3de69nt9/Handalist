import javax.swing.*;
public class GameWindow extends JFrame
{
    public GameWindow()
    {
        super("The Handalist");
        setSize(1280, 720);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Menu menu = new Menu();
        add(menu);
    }
}