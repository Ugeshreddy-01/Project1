import javax.swing.*;
import java.awt.*;
import javax.imageio.ImageIO;
import java.io.File;

public class FriendsIndex extends JFrame {

    Image background;

    FriendsIndex() {
        setTitle("My Friends World ❤️");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        try {
            background = ImageIO.read(new File("background.png"));
        } catch (Exception e) {
            System.out.println("Background image not found!");
        }

        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                if (background != null) {
                    g.drawImage(background, 0, 0,
                            getWidth(), getHeight(), this);
                }
            }
        };

        panel.setLayout(new BorderLayout());

        JLabel title = new JLabel(
            "❤️ MY FRIENDS FOREVER ❤️",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(new Color(0, 0, 0, 150));

        JTextArea friends = new JTextArea(
            "  ✨ MY SPECIAL FRIENDS ✨\n\n" +
            "  1. Ugesh\n" +
            "  2. Chethan\n" +
            "  3. Jaswanth\n" +
            "  4. Keshav\n" +
            "  5. Shashi\n" +
            "  6. Suresh\n" +
            "  7. Chaithanya\n" +
            "  8. Vasu\n\n" +
            "  Friendship Never Ends! 💕"
        );

        friends.setFont(new Font("Arial", Font.BOLD, 23));
        friends.setForeground(Color.WHITE);
        friends.setBackground(new Color(0, 0, 0, 170));
        friends.setEditable(false);
        friends.setOpaque(true);

        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);
        center.add(friends);

        panel.add(title, BorderLayout.NORTH);
        panel.add(center, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new FriendsIndex();
    }
}
