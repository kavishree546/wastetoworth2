import javax.swing.*;
import java.awt.*;

public class AcceptRequestFrame extends JFrame {

    private PickupService pickupService;
    private String username;

    public AcceptRequestFrame(String username) {
        this.username = username;
        this.pickupService = new PickupService();

        setTitle("Accept Pickup Request");
        setSize(400, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 10, 10));

        JLabel lblId = new JLabel("Enter Request ID to Accept:", SwingConstants.CENTER);
        JTextField txtId = new JTextField();

        JButton btnAccept = new JButton("Accept Request");
        JButton btnBack = new JButton("Back to Dashboard");

        add(lblId);
        add(txtId);
        add(btnAccept);
        add(btnBack);

        // ✅ Accept request action
        btnAccept.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                boolean success = pickupService.acceptRequest(id);

                if (success) {
                    JOptionPane.showMessageDialog(this, "✅ Request Accepted Successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Invalid Request ID!");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "❌ Please enter a valid numeric ID");
            }
        });

        // ✅ Back button action
        btnBack.addActionListener(e -> {
            dispose(); // close current frame
            new CollectorFrame(new User(username, "", "", "collector", "")); // go back
        });

        setVisible(true);
    }
}
