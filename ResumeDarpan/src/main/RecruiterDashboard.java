package main;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class RecruiterDashboard extends JFrame {

    Color cream = new Color(250, 248, 255);
    Color lavender = new Color(239, 233, 255);
    Color peach = new Color(255, 230, 211);
    Color mint = new Color(218, 246, 237);
    Color purple = new Color(112, 79, 183);
    Color text = new Color(55, 53, 75);

    JPanel content;

    public RecruiterDashboard() {

        setTitle("ResumeDarpan - Recruiter Dashboard");
        setSize(1150, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setBackground(lavender);
        sidebar.setPreferredSize(new Dimension(230, 720));
        sidebar.setLayout(
            new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        sidebar.setBorder(new EmptyBorder(25, 15, 25, 15));

        JLabel logo = new JLabel("ResumeDarpan");
        logo.setFont(new Font("Arial", Font.BOLD, 23));
        logo.setForeground(purple);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(12));
        sidebar.add(new JLabel("Recruiter Workspace"));
        sidebar.add(Box.createVerticalStrut(40));

        addButton(sidebar, "Overview", () -> showOverview());
        addButton(sidebar, "Post a Job", () -> showPostJob());
        addButton(sidebar, "Manage Jobs", () -> showJobs());
        addButton(sidebar, "View Candidates", () -> showCandidates());

        sidebar.add(Box.createVerticalGlue());

        addButton(sidebar, "Logout", () -> {
            dispose();
            new ResumeDarpan();
        });

        content = new JPanel();
        content.setBackground(cream);
        content.setBorder(new EmptyBorder(30, 30, 30, 30));

        add(sidebar, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);

        showOverview();
        setVisible(true);
    }

    private void addButton(JPanel panel, String name,
            Runnable action) {

        JButton button = new JButton(name);
        button.setFont(new Font("Arial", Font.PLAIN, 15));
        button.setBackground(Color.WHITE);
        button.setForeground(text);
        button.setFocusPainted(false);
        button.setMaximumSize(new Dimension(200, 45));

        button.addActionListener(e -> action.run());

        panel.add(button);
        panel.add(Box.createVerticalStrut(12));
    }

    private void preparePage(String title) {

        content.removeAll();
        content.setLayout(new BorderLayout(15, 25));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(text);

        content.add(heading, BorderLayout.NORTH);
    }

    private void refresh() {

        content.revalidate();
        content.repaint();
    }

    private int countRecords(String table) {

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                 "SELECT COUNT(*) FROM " + table)) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            showError(e);
        }

        return 0;
    }

    private JPanel createCard(String title, int number,
            Color color) {

        JPanel card = new JPanel(new GridLayout(2, 1));
        card.setBackground(color);
        card.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel name = new JLabel(title);
        name.setFont(new Font("Arial", Font.BOLD, 17));

        JLabel value = new JLabel(String.valueOf(number));
        value.setFont(new Font("Arial", Font.BOLD, 38));

        card.add(name);
        card.add(value);

        return card;
    }

    private void showOverview() {

        preparePage("Welcome, Recruiter!");

        JPanel cards = new JPanel(new GridLayout(1, 3, 15, 15));
        cards.setBackground(cream);

        cards.add(createCard("Posted Jobs",
                countRecords("jobs"), peach));

        cards.add(createCard("Uploaded Resumes",
                countRecords("resumes"), lavender));

        cards.add(createCard("Applications",
                countRecords("applications"), mint));

        JPanel body = new JPanel(new BorderLayout(0, 25));
        body.setBackground(cream);

        cards.setPreferredSize(new Dimension(800, 160));
        body.add(cards, BorderLayout.NORTH);

        JLabel message = new JLabel(
            "<html><h2>Recruitment Workspace</h2>"
            + "Post opportunities, review resumes and "
            + "discover suitable candidates.</html>");

        body.add(message, BorderLayout.CENTER);

        content.add(body, BorderLayout.CENTER);

        refresh();
    }

    private void showPostJob() {

        preparePage("Post a New Job");

        JPanel form = new JPanel(new GridLayout(7, 2, 15, 15));
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(25, 25, 25, 25));

        JTextField company = new JTextField();
        JTextField title = new JTextField();
        JTextField salary = new JTextField();
        JTextField location = new JTextField();
        JTextField skills = new JTextField();
        JTextField description = new JTextField();

        form.add(new JLabel("Company Name"));
        form.add(company);

        form.add(new JLabel("Job Title"));
        form.add(title);

        form.add(new JLabel("Salary"));
        form.add(salary);

        form.add(new JLabel("Location"));
        form.add(location);

        form.add(new JLabel("Required Skills"));
        form.add(skills);

        form.add(new JLabel("Job Description"));
        form.add(description);

        JButton post = new JButton("Publish Job");
        post.setBackground(purple);
        post.setForeground(Color.WHITE);

        form.add(new JLabel(""));
        form.add(post);

        post.addActionListener(e -> {

            if (company.getText().trim().isEmpty()
                    || title.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Enter company name and job title.");
                return;
            }

            String sql = "INSERT INTO jobs "
                + "(company, title, salary, location, skills, description)"
                + " VALUES (?, ?, ?, ?, ?, ?)";

            try (Connection con = DatabaseConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, company.getText());
                ps.setString(2, title.getText());
                ps.setString(3, salary.getText());
                ps.setString(4, location.getText());
                ps.setString(5, skills.getText());
                ps.setString(6, description.getText());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                    "Job posted successfully!");

                showJobs();

            } catch (SQLException ex) {
                showError(ex);
            }
        });

        content.add(form, BorderLayout.CENTER);

        refresh();
    }

    private void showJobs() {

        preparePage("Manage Posted Jobs");

        DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Company", "Job Title",
                         "Salary", "Location", "Skills"}, 0) {

            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM jobs")) {

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("company"),
                    rs.getString("title"),
                    rs.getString("salary"),
                    rs.getString("location"),
                    rs.getString("skills")
                });
            }

        } catch (SQLException e) {
            showError(e);
        }

        JTable table = new JTable(model);
        table.setRowHeight(35);
        table.getTableHeader().setBackground(lavender);

        content.add(new JScrollPane(table), BorderLayout.CENTER);

        JButton delete = new JButton("Delete Selected Job");

        delete.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                    "Please select a job.");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                "Delete this job?", "Confirm",
                JOptionPane.YES_NO_OPTION);

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            int id = (int) model.getValueAt(row, 0);

            try (Connection con = DatabaseConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(
                     "DELETE FROM jobs WHERE id = ?")) {

                ps.setInt(1, id);
                ps.executeUpdate();

                showJobs();

            } catch (SQLException ex) {
                showError(ex);
            }
        });

        content.add(delete, BorderLayout.SOUTH);

        refresh();
    }

    private void showCandidates() {

        preparePage("Candidate Applications");

        DefaultTableModel model = new DefaultTableModel(
            new String[]{
                "Application ID", "Student Email",
                "Company", "Job Title", "Status"
            }, 0
        ) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                 "SELECT a.id, a.student_email, j.company, "
                 + "j.title, a.status FROM applications a "
                 + "JOIN jobs j ON a.job_id = j.id")) {

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("student_email"),
                    rs.getString("company"),
                    rs.getString("title"),
                    rs.getString("status")
                });
            }

        } catch (SQLException e) {
            showError(e);
        }

        JTable table = new JTable(model);
        table.setRowHeight(40);
        table.getTableHeader().setBackground(lavender);
        table.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        content.add(new JScrollPane(table),
                BorderLayout.CENTER);

        JButton view = new JButton("View Resume");
        JButton shortlist = new JButton("Shortlist");
        JButton reject = new JButton("Reject");

        view.setBackground(lavender);

        shortlist.setBackground(new Color(218, 246, 237));

        reject.setBackground(new Color(255, 220, 220));

        view.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                    "Please select a candidate.");
                return;
            }

            String email = model.getValueAt(row, 1).toString();

            try (Connection con =
                    DatabaseConnection.getConnection();

                 PreparedStatement ps = con.prepareStatement(
                    "SELECT id FROM resumes "
                    + "WHERE student_email = ? "
                    + "ORDER BY id DESC LIMIT 1")) {

                ps.setString(1, email);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        viewResume(rs.getInt("id"));
                    } else {
                        JOptionPane.showMessageDialog(this,
                            "No resume found.");
                    }
                }

            } catch (SQLException ex) {
                showError(ex);
            }
        });

        shortlist.addActionListener(e ->
            updateApplicationStatus(table, "Shortlisted"));

        reject.addActionListener(e ->
            updateApplicationStatus(table, "Rejected"));

        JPanel buttons = new JPanel(new FlowLayout());
        buttons.setBackground(cream);

        buttons.add(view);
        buttons.add(shortlist);
        buttons.add(reject);

        content.add(buttons, BorderLayout.SOUTH);

        refresh();
    }


    private void updateApplicationStatus(
            JTable table, String status) {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(this,
                "Please select a candidate.");

            return;
        }

        int id = (int) table.getValueAt(row, 0);

        try (Connection con =
                DatabaseConnection.getConnection();

             PreparedStatement ps = con.prepareStatement(
                "UPDATE applications SET status = ? "
                + "WHERE id = ?")) {

            ps.setString(1, status);
            ps.setInt(2, id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                "Candidate " + status + " successfully!");

            showCandidates();

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void viewResume(int id) {

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT * FROM resumes WHERE id = ?")) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    JTextArea resume = new JTextArea(
                        rs.getString("resume_text"));

                    JTextArea result = new JTextArea(
                        rs.getString("screening_result"));

                    resume.setEditable(false);
                    resume.setLineWrap(true);
                    resume.setWrapStyleWord(true);
                    resume.setCaretPosition(0);

                    result.setEditable(false);
                    result.setLineWrap(true);
                    result.setWrapStyleWord(true);
                    result.setCaretPosition(0);

                    JTabbedPane tabs = new JTabbedPane();

                    tabs.addTab("Screening Results",
                        new JScrollPane(result));

                    tabs.addTab("Extracted Resume",
                        new JScrollPane(resume));

                    tabs.setPreferredSize(new Dimension(700, 450));

                    JOptionPane.showMessageDialog(this,
                        tabs, "Candidate Details",
                        JOptionPane.PLAIN_MESSAGE);
                }
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void showError(Exception e) {

        JOptionPane.showMessageDialog(this,
            e.getMessage(), "Database Error",
            JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
            () -> new RecruiterDashboard());
    }
}