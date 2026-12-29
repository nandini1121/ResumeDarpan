
package main;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.geom.*;

public class ResumeDarpan extends JFrame {

    private Color purple = new Color(112, 79, 183);
    private Color darkPurple = new Color(48, 43, 91);
    private Color peach = new Color(255, 224, 198);
    private Color lavender = new Color(239, 233, 255);
    private Color grey = new Color(105, 105, 125);

    private JTextField emailField;
    private JPasswordField passwordField;

    private boolean studentSelected = true;
    private JPanel studentCard;
    private JPanel recruiterCard;

    public ResumeDarpan() {
        setTitle("ResumeDarpan");
        setSize(1100, 700);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new GridLayout(1, 2));
        main.add(createLeftPanel());
        main.add(createRightPanel());

        add(main);
        setVisible(true);
    }

    // LEFT SIDE DESIGN
    private JPanel createLeftPanel() {

        JPanel left = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(new Color(255, 239, 220));
                g2.fillOval(-180, -180, 450, 350);

                g2.setColor(new Color(239, 232, 255));
                g2.fillOval(-150, 490, 480, 350);

                g2.setColor(new Color(246, 242, 255));
                g2.fillOval(480, 100, 250, 280);
            }
        };

        left.setBackground(new Color(255, 252, 249));

        JLabel logo = new JLabel("▤");
        logo.setFont(new Font("Arial", Font.BOLD, 75));
        logo.setForeground(purple);
        logo.setBounds(95, 90, 150, 85);

        JLabel title = new JLabel(
                "<html>Resume<span style='color:#704FB7'>Darpan</span></html>");
        title.setFont(new Font("Arial", Font.BOLD, 43));
        title.setForeground(darkPurple);
        title.setBounds(90, 185, 550, 65);

        JLabel underline = new JLabel("━━━━━━━━━━━━━━━━━━━━");
        underline.setForeground(new Color(240, 181, 130));
        underline.setFont(new Font("Arial", Font.BOLD, 18));
        underline.setBounds(95, 240, 400, 25);

        JLabel heading = new JLabel(
                "<html>AI-Powered Resume Screening &<br>Job Matching System</html>");
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(darkPurple);
        heading.setBounds(95, 295, 550, 75);

        JLabel description = new JLabel(
                "Discover your strengths. Get the right opportunities.");
        description.setFont(new Font("Arial", Font.PLAIN, 17));
        description.setForeground(grey);
        description.setBounds(95, 380, 550, 35);

        JLabel features = new JLabel(
                "<html><center>✦ AI Matching"
                + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; ◈ Job Recommendations"
                + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; ⚡ Smart Hiring</center></html>");
        features.setFont(new Font("Arial", Font.BOLD, 15));
        features.setForeground(purple);
        features.setBounds(70, 465, 650, 45);

        JLabel bottomText = new JLabel(
                "Your career journey starts here.");
        bottomText.setFont(new Font("Arial", Font.ITALIC, 16));
        bottomText.setForeground(grey);
        bottomText.setBounds(95, 555, 400, 35);

        left.add(logo);
        left.add(title);
        left.add(underline);
        left.add(heading);
        left.add(description);
        left.add(features);
        left.add(bottomText);

        return left;
    }

    // RIGHT SIDE DESIGN
    private JPanel createRightPanel() {

        JPanel right = new JPanel(new GridBagLayout());
        right.setBackground(new Color(250, 248, 255));

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(238, 232, 247), 1, true),
                new EmptyBorder(35, 38, 30, 38)));

        card.setPreferredSize(new Dimension(460, 555));

        JLabel welcome = new JLabel("Welcome Back!");
        welcome.setFont(new Font("Arial", Font.BOLD, 30));
        welcome.setForeground(darkPurple);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Select your role to continue");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitle.setForeground(grey);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        studentCard = createRoleCard(
                "🎓", "Student", "Take assessments & view results");

        recruiterCard = createRoleCard(
                "💼", "Recruiter", "Create & manage job postings");

        studentCard.setBorder(new LineBorder(purple, 2, true));

        JPanel roles = new JPanel(new GridLayout(1, 2, 18, 0));
        roles.setBackground(Color.WHITE);
        roles.add(studentCard);
        roles.add(recruiterCard);
        roles.setMaximumSize(new Dimension(380, 155));

        emailField = createTextField("Email Address");
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 16));
        passwordField.setText("");
        styleField(passwordField, "Password");

        JPanel emailBox = fieldBox("✉", emailField);
        JPanel passwordBox = fieldBox("▣", passwordField);

        JButton login = new JButton("Login   →") {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(145, 108, 207),
                        getWidth(), getHeight(),
                        new Color(100, 70, 173));

                g2.setPaint(gradient);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 35, 35);
                super.paintComponent(g);
            }
        };

        login.setFont(new Font("Arial", Font.BOLD, 18));
        login.setForeground(Color.WHITE);
        login.setContentAreaFilled(false);
        login.setBorderPainted(false);
        login.setFocusPainted(false);
        login.setAlignmentX(Component.CENTER_ALIGNMENT);
        login.setMaximumSize(new Dimension(380, 48));

        login.addActionListener(e -> loginUser());

        JLabel or = new JLabel("────────────  or  ────────────");
        or.setForeground(new Color(175, 170, 185));
        or.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel signupPanel = new JPanel();
        signupPanel.setBackground(Color.WHITE);

        JLabel question = new JLabel("Don't have an account? ");
        question.setForeground(grey);

        JButton signup = new JButton("Sign Up");
        signup.addActionListener(e -> signUpUser());
        signup.setForeground(purple);
        signup.setFont(new Font("Arial", Font.BOLD, 14));
        signup.setBorderPainted(false);
        signup.setContentAreaFilled(false);
        signup.setFocusPainted(false);

        signup.addActionListener(e -> JOptionPane.showMessageDialog(
                this, "Registration screen will be added next."));

        signupPanel.add(question);
        signupPanel.add(signup);

        card.add(welcome);
        card.add(Box.createVerticalStrut(8));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(27));
        card.add(roles);
        card.add(Box.createVerticalStrut(22));
        card.add(emailBox);
        card.add(Box.createVerticalStrut(15));
        card.add(passwordBox);
        card.add(Box.createVerticalStrut(22));
        card.add(login);
        card.add(Box.createVerticalStrut(15));
        card.add(or);
        card.add(Box.createVerticalStrut(8));
        card.add(signupPanel);

        right.add(card);

        return right;
    }

    // ROLE SELECTION CARD
    private JPanel createRoleCard(String icon, String role, String description) {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(new Color(230, 228, 235), 1, true));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Arial", Font.PLAIN, 34));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel name = new JLabel(role);
        name.setFont(new Font("Arial", Font.BOLD, 19));
        name.setForeground(darkPurple);
        name.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel desc = new JLabel(
                "<html><center>" + description + "</center></html>");
        desc.setFont(new Font("Arial", Font.PLAIN, 12));
        desc.setForeground(grey);
        desc.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(Box.createVerticalStrut(18));
        panel.add(iconLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(name);
        panel.add(Box.createVerticalStrut(8));
        panel.add(desc);

        panel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                studentSelected = role.equals("Student");
                updateRoleCards();
            }
        });

        return panel;
    }

    private void updateRoleCards() {
        studentCard.setBorder(new LineBorder(
                studentSelected ? purple : new Color(230, 228, 235),
                studentSelected ? 2 : 1, true));

        recruiterCard.setBorder(new LineBorder(
                !studentSelected ? purple : new Color(230, 228, 235),
                !studentSelected ? 2 : 1, true));

        studentCard.setBackground(studentSelected ? lavender : Color.WHITE);
        recruiterCard.setBackground(!studentSelected ? lavender : Color.WHITE);

        studentCard.repaint();
        recruiterCard.repaint();
    }

    // TEXT FIELD
    private JTextField createTextField(String hint) {
        JTextField field = new JTextField();
        field.setFont(new Font("Arial", Font.PLAIN, 15));
        styleField(field, hint);
        return field;
    }

    private void styleField(JTextField field, String hint) {
        field.setBorder(new EmptyBorder(10, 8, 10, 8));
        field.setToolTipText(hint);
    }

    private JPanel fieldBox(String icon, JTextField field) {

        JPanel box = new JPanel(new BorderLayout(10, 0));
        box.setBackground(Color.WHITE);
        box.setBorder(new CompoundBorder(
                new LineBorder(new Color(225, 222, 232), 1, true),
                new EmptyBorder(5, 13, 5, 13)));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Arial", Font.BOLD, 19));
        iconLabel.setForeground(purple);

        box.add(iconLabel, BorderLayout.WEST);
        box.add(field, BorderLayout.CENTER);
        box.setMaximumSize(new Dimension(380, 50));

        return box;
    }

    // LOGIN ACTION
    private void signUpUser() {

        JTextField name = new JTextField();
        JTextField email = new JTextField();
        JPasswordField password = new JPasswordField();

        String[] roles = {"Student", "Recruiter"};

        JComboBox<String> role = new JComboBox<>(roles);

        Object[] fields = {
            "Full Name:", name,
            "Email:", email,
            "Password:", password,
            "Register As:", role
        };

        int option = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Create Your ResumeDarpan Account",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (option == JOptionPane.OK_OPTION) {

            String userName = name.getText().trim();
            String userEmail = email.getText().trim();
            String userPassword =
                    new String(password.getPassword());

            String userRole =
                    (String) role.getSelectedItem();

            if (userName.isEmpty() ||
                    userEmail.isEmpty() ||
                    userPassword.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please fill all the fields.");

                return;
            }

            if (!userEmail.matches(
                    "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

                JOptionPane.showMessageDialog(this,
                        "Please enter a valid email.");

                return;
            }

            if (userPassword.length() < 8) {

                JOptionPane.showMessageDialog(this,
                        "Password must have at least 8 characters.");

                return;
            }

            try {

                boolean registered = UserDAO.register(
                        userName,
                        userEmail,
                        userPassword,
                        userRole);

                if (registered) {

                    JOptionPane.showMessageDialog(this,
                            "Account created successfully! "
                            + "You can now log in.");
                }

            } catch (java.sql.SQLIntegrityConstraintViolationException e) {

                JOptionPane.showMessageDialog(this,
                        "This email is already registered.");

            } catch (Exception e) {

                JOptionPane.showMessageDialog(this,
                        "Registration failed: " + e.getMessage());
            }
        }
    }

    private void loginUser() {

        String email = emailField.getText().trim();

        String password =
                new String(passwordField.getPassword());

        String role = studentSelected
                ? "Student" : "Recruiter";

        if (email.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please enter your email and password.");

            return;
        }

        try {

            boolean valid = UserDAO.login(
                    email, password, role);

            if (valid) {

                JOptionPane.showMessageDialog(this,
                        "Login successful!");

                if (studentSelected) {

                	new StudentDashboard(email);

                } else {

                    new RecruiterDashboard();
                }

                dispose();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid email, password or role.");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Login failed: " + e.getMessage());
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ResumeDarpan());
    }
}
