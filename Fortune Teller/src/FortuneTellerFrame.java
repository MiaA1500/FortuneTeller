import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Random;

public class FortuneTellerFrame extends JFrame {

    JPanel mainPnl;

    JPanel topPnl;
    JLabel topText;
    ImageIcon topIcon;
    JLabel label;

    JPanel centerPnl;
    JTextArea textArea;
    JScrollPane scrollPane;

    JPanel bottomPnl;
    JButton fortuneBtn;
    JButton quit;

    ArrayList<String> fortunes;

    int previousFortune;

    public FortuneTellerFrame() {

        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());

        createTopPanel();
        mainPnl.add(topPnl, BorderLayout.NORTH);

        createMiddlePanel();
        mainPnl.add(centerPnl, BorderLayout.CENTER);

        createBottomPanel();
        mainPnl.add(bottomPnl, BorderLayout.SOUTH);

        add(mainPnl);
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void createTopPanel() {
        topPnl = new JPanel();

        topIcon = new ImageIcon("src/fortune.png");
        label = new JLabel("Fortune Teller", topIcon, JLabel.CENTER);
        label.setVerticalTextPosition(JLabel.BOTTOM);
        label.setHorizontalTextPosition(JLabel.CENTER);

        topPnl.add(label);

    }

    private void createMiddlePanel() {
        centerPnl = new JPanel();

        textArea = new JTextArea(5, 25);
        scrollPane = new JScrollPane(textArea);

        centerPnl.add(scrollPane, BorderLayout.CENTER);
    }

    private void createBottomPanel() {
        bottomPnl = new JPanel();

        fortunes = new ArrayList<String>();

        fortunes.add("The Reds will beat the Dodgers tomorrow.");
        fortunes.add("The Bengals will beat the Broncos tonight.");
        fortunes.add("You will get a piece of chocolate today.");
        fortunes.add("You will not stub your toe today.");
        fortunes.add("You will press the button to get a new fortune.");

        fortuneBtn = new JButton("Get a Fortune!");
        fortuneBtn.addActionListener(
                (ActionEvent e) -> {
                    Random randomGenerator = new Random();
                    int randomNumber = randomGenerator.nextInt(fortunes.size());

                    while (randomNumber == previousFortune) {
                        randomNumber = randomGenerator.nextInt(fortunes.size());
                    }

                    textArea.append(fortunes.get(randomNumber) + "\n");
                    textArea.setCaretPosition(textArea.getDocument().getLength());
                    previousFortune = randomNumber;
                }
        );

        quit = new JButton("Quit");
        quit.addActionListener((ActionEvent ae) -> System.exit(0));

        bottomPnl.add(fortuneBtn);
        bottomPnl.add(quit);
    }

}
