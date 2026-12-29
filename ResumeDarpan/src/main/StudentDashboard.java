package main;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.File;

public class StudentDashboard extends JFrame {

    Color purple = new Color(112, 79, 183);
    Color lavender = new Color(239, 233, 255);
    Color cream = new Color(250, 248, 255);
    Color peach = new Color(255, 230, 211);
    Color mint = new Color(218, 246, 237);
    Color blue = new Color(224, 239, 255);
    Color text = new Color(55, 53, 75);

    JPanel content;
    private String studentEmail;
    java.util.ArrayList<String> applications =
            new java.util.ArrayList<>();

    public StudentDashboard(String email) {

        this.studentEmail = email;
        setTitle("ResumeDarpan - Student Dashboard");
        setSize(1150, 720);
        setMinimumSize(new Dimension(950, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(Color.WHITE);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(25, 15, 20, 15));

        JLabel logo = new JLabel("ResumeDarpan");
        logo.setFont(new Font("Arial", Font.BOLD, 21));
        logo.setForeground(purple);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(40));

        addNavButton(sidebar, "Overview", () -> showOverview());
        addNavButton(sidebar, "Upload Resume", () -> showUpload());
        addNavButton(sidebar, "Resume Results", () -> showResults());
        addNavButton(sidebar, "Recommended Jobs", () -> showJobs());
        addNavButton(sidebar, "My Applications", () -> showApplications());

        sidebar.add(Box.createVerticalGlue());

        addNavButton(sidebar, "Logout", () -> {
            dispose();
            new ResumeDarpan();
        });

        // MAIN CONTENT
        content = new JPanel(new BorderLayout());
        content.setBackground(cream);
        content.setBorder(new EmptyBorder(30, 35, 30, 35));

        add(sidebar, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);

        showOverview();
        setVisible(true);
    }

    private void addNavButton(JPanel panel, String name, Runnable action) {
        JButton button = new JButton(name);
        button.setFont(new Font("Arial", Font.PLAIN, 15));
        button.setForeground(text);
        button.setBackground(Color.WHITE);
        button.setBorder(new EmptyBorder(13, 12, 13, 12));
        button.setMaximumSize(new Dimension(190, 48));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFocusPainted(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.addActionListener(e -> action.run());

        panel.add(button);
        panel.add(Box.createVerticalStrut(8));
    }

    private void showOverview() {
        content.removeAll();

        JLabel heading = new JLabel("Student Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(text);

        JLabel subtitle = new JLabel(
                "Welcome! Track your resume and career opportunities.");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));

        JPanel top = new JPanel();
        top.setBackground(cream);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.add(heading);
        top.add(Box.createVerticalStrut(8));
        top.add(subtitle);

        JPanel stats = new JPanel(new GridLayout(1, 3, 18, 18));
        stats.setBackground(cream);
        stats.add(createCard("Resume Status", "Not uploaded", peach));
        stats.add(createCard("Skills Detected", "0 Skills", lavender));
        stats.add(createCard("Job Matches", "0 Jobs", mint));

        JPanel actions = new JPanel(new GridLayout(2, 2, 18, 18));
        actions.setBackground(cream);
        actions.add(createActionCard("Upload Resume",
                "Upload your latest resume.",
                () -> showUpload()));
        actions.add(createActionCard("Resume Results",
                "View your screening results.",
                () -> showResults()));
        actions.add(createActionCard("Recommended Jobs",
                "Explore suitable job openings.",
                () -> showJobs()));
        actions.add(createActionCard("My Applications",
                "Track your applications.",
                () -> showApplications()));

        JPanel middle = new JPanel(new BorderLayout(0, 25));
        middle.setBackground(cream);
        middle.add(stats, BorderLayout.NORTH);
        middle.add(actions, BorderLayout.CENTER);

        content.add(top, BorderLayout.NORTH);
        content.add(middle, BorderLayout.CENTER);

        refresh();
    }

    private JPanel createCard(String title, String value, Color color) {
        JPanel card = new JPanel();
        card.setBackground(color);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(22, 20, 22, 20));

        JLabel name = new JLabel(title);
        name.setFont(new Font("Arial", Font.PLAIN, 15));

        JLabel number = new JLabel(value);
        number.setFont(new Font("Arial", Font.BOLD, 23));
        number.setForeground(purple);

        card.add(name);
        card.add(Box.createVerticalStrut(15));
        card.add(number);

        return card;
    }

    private JPanel createActionCard(String title, String description,
                                    Runnable action) {
        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(225, 220, 235), 1, true),
                new EmptyBorder(20, 20, 20, 20)));

        JLabel name = new JLabel(title);
        name.setFont(new Font("Arial", Font.BOLD, 19));
        name.setForeground(purple);

        JLabel desc = new JLabel(description);
        desc.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton button = new JButton("Open →");
        button.setBackground(lavender);
        button.setFocusPainted(false);
        button.addActionListener(e -> action.run());

        card.add(name);
        card.add(Box.createVerticalStrut(12));
        card.add(desc);
        card.add(Box.createVerticalStrut(18));
        card.add(button);

        return card;
    }


private void showUpload() {

    content.removeAll();
    content.setLayout(new BorderLayout(0, 20));

    JLabel heading = new JLabel("Upload Your Resume");
    heading.setFont(new Font("Arial", Font.BOLD, 30));
    heading.setForeground(text);

    JLabel subtitle = new JLabel(
        "Upload your resume to discover your skills and job matches."
    );

    JPanel top = new JPanel();
    top.setBackground(cream);
    top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
    top.add(heading);
    top.add(Box.createVerticalStrut(10));
    top.add(subtitle);

    JPanel uploadBox = new JPanel();
    uploadBox.setBackground(Color.WHITE);
    uploadBox.setLayout(new BoxLayout(uploadBox, BoxLayout.Y_AXIS));
    uploadBox.setBorder(new CompoundBorder(
        new LineBorder(purple, 2, true),
        new EmptyBorder(45, 30, 45, 30)
    ));

    JLabel icon = new JLabel("↑");
    icon.setFont(new Font("Arial", Font.BOLD, 55));
    icon.setForeground(purple);
    icon.setAlignmentX(Component.CENTER_ALIGNMENT);

    JLabel title = new JLabel("Drop your resume here");
    title.setFont(new Font("Arial", Font.BOLD, 23));
    title.setAlignmentX(Component.CENTER_ALIGNMENT);

    JLabel formats = new JLabel("Supported formats: PDF and DOCX");
    formats.setForeground(Color.GRAY);
    formats.setAlignmentX(Component.CENTER_ALIGNMENT);

    JLabel fileStatus = new JLabel("No file selected");
    fileStatus.setAlignmentX(Component.CENTER_ALIGNMENT);

    JButton choose = new JButton("Choose Resume");
    choose.setBackground(lavender);
    choose.setAlignmentX(Component.CENTER_ALIGNMENT);

    JButton remove = new JButton("Remove File");
    remove.setAlignmentX(Component.CENTER_ALIGNMENT);
    remove.setVisible(false);

    JButton screen = new JButton("Screen My Resume");
    screen.setBackground(purple);
    screen.setForeground(Color.WHITE);
    screen.setFont(new Font("Arial", Font.BOLD, 16));
    screen.setAlignmentX(Component.CENTER_ALIGNMENT);
    screen.setEnabled(false);

    final File[] selectedFile = {null};

    choose.addActionListener(e -> {

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select Your Resume");

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();
            String name = file.getName().toLowerCase();

            if (name.endsWith(".pdf") || name.endsWith(".docx")) {

                selectedFile[0] = file;

                fileStatus.setText(
                    "Selected: " + file.getName()
                    + " | " + (file.length() / 1024) + " KB"
                );

                remove.setVisible(true);
                screen.setEnabled(true);

            } else {
                JOptionPane.showMessageDialog(this,
                    "Please select a PDF or DOCX file.");
            }
        }
    });

    remove.addActionListener(e -> {

        selectedFile[0] = null;
        fileStatus.setText("No file selected");

        remove.setVisible(false);
        screen.setEnabled(false);
    });

    screen.addActionListener(e -> {

        if (selectedFile[0] != null) {

            try {

                String resumeText =
                    ResumeExtractor.extractText(selectedFile[0]);

                String result =
                	    ScreeningClient.screen(resumeText);
                ResumeDAO.saveResume(
                	    studentEmail,
                	    selectedFile[0].getName(),
                	    resumeText,
                	    result
                	);

                	JTextArea extractedArea = new JTextArea(resumeText);
                	extractedArea.setEditable(false);
                	extractedArea.setLineWrap(true);
                	extractedArea.setWrapStyleWord(true);
                	extractedArea.setCaretPosition(0);

                	JTextArea resultArea = new JTextArea(result);
                	resultArea.setEditable(false);
                	resultArea.setLineWrap(true);
                	resultArea.setWrapStyleWord(true);
                	resultArea.setCaretPosition(0);

                	JTabbedPane tabs = new JTabbedPane();

                	tabs.addTab("Screening Results",
                	    new JScrollPane(resultArea));

                	tabs.addTab("Extracted Resume",
                	    new JScrollPane(extractedArea));

                	tabs.setPreferredSize(new Dimension(700, 450));

                	JOptionPane.showMessageDialog(this,
                	    tabs,
                	    "Resume Analysis - " + selectedFile[0].getName(),
                	    JOptionPane.PLAIN_MESSAGE);

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage());
            }
        }
    });

    uploadBox.add(icon);
    uploadBox.add(Box.createVerticalStrut(15));
    uploadBox.add(title);
    uploadBox.add(Box.createVerticalStrut(10));
    uploadBox.add(formats);
    uploadBox.add(Box.createVerticalStrut(25));
    uploadBox.add(choose);
    uploadBox.add(Box.createVerticalStrut(15));
    uploadBox.add(fileStatus);
    uploadBox.add(Box.createVerticalStrut(15));
    uploadBox.add(remove);
    uploadBox.add(Box.createVerticalStrut(20));
    uploadBox.add(screen);

    content.add(top, BorderLayout.NORTH);
    content.add(uploadBox, BorderLayout.CENTER);

    refresh();
}


    private void showResults() {
        content.removeAll();
        addSimplePage("Resume Screening Results",
                "Your detected skills, match score and missing skills will appear here after resume extraction.");
    }


    private void showJobs() {

        content.removeAll();
        content.setLayout(new BorderLayout(0, 20));

        JLabel heading = new JLabel("Available Jobs");
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(text);

        JPanel jobsPanel = new JPanel(
            new GridLayout(0, 3, 18, 18));

        jobsPanel.setBackground(cream);

        Color[] colors = {peach, mint, lavender, blue};

        int count = 0;

        try (java.sql.Connection con =
                DatabaseConnection.getConnection();

             java.sql.Statement st = con.createStatement();

             java.sql.ResultSet rs =
                st.executeQuery("SELECT * FROM jobs")) {

            while (rs.next()) {

                jobsPanel.add(createJobCard(
                    rs.getString("company"),
                    rs.getString("title"),
                    rs.getString("salary"),
                    rs.getString("location"),
                    colors[count % colors.length]
                ));

                count++;
            }

        } catch (java.sql.SQLException e) {

            JOptionPane.showMessageDialog(this,
                "Database Error: " + e.getMessage());
        }

        if (count == 0) {

            jobsPanel.add(new JLabel(
                "No jobs have been posted yet."));
        }

        heading.setText("Available Jobs (" + count + ")");

        JScrollPane scroll = new JScrollPane(jobsPanel);
        scroll.setBorder(null);

        content.add(heading, BorderLayout.NORTH);
        content.add(scroll, BorderLayout.CENTER);

        refresh();
    }
private JPanel createJobCard(String company, String job,
        String salary, String location, Color cardColor) {

    JPanel card = new JPanel(new BorderLayout(0, 10));
    card.setBackground(Color.WHITE);
    card.setBorder(new CompoundBorder(
        new LineBorder(new Color(215, 215, 215), 1, true),
        new EmptyBorder(8, 8, 8, 8)
    ));

    JPanel details = new JPanel();
    details.setBackground(cardColor);
    details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
    details.setBorder(new EmptyBorder(18, 15, 18, 15));

    JLabel date = new JLabel("Recently posted");
    date.setFont(new Font("Arial", Font.PLAIN, 12));

    JLabel companyName = new JLabel(company);
    companyName.setFont(new Font("Arial", Font.BOLD, 14));

    JLabel jobName = new JLabel(
        "<html><div style='width:180px'>" + job + "</div></html>"
    );
    jobName.setFont(new Font("Arial", Font.BOLD, 19));

    JLabel type = new JLabel("Full time  |  Entry level  |  Remote");
    type.setFont(new Font("Arial", Font.PLAIN, 11));

    JButton bookmark = new JButton("☆");
    bookmark.setFocusPainted(false);

    bookmark.addActionListener(e -> {
        if (bookmark.getText().equals("☆")) {
            bookmark.setText("★");
        } else {
            bookmark.setText("☆");
        }
    });

    JPanel dateRow = new JPanel(new BorderLayout());
    dateRow.setOpaque(false);
    dateRow.add(date, BorderLayout.WEST);
    dateRow.add(bookmark, BorderLayout.EAST);

    details.add(dateRow);
    details.add(Box.createVerticalStrut(25));
    details.add(companyName);
    details.add(Box.createVerticalStrut(8));
    details.add(jobName);
    details.add(Box.createVerticalStrut(20));
    details.add(type);

    JLabel pay = new JLabel(salary);
    pay.setFont(new Font("Arial", Font.BOLD, 15));

    JLabel place = new JLabel(location);
    place.setForeground(Color.GRAY);

    JButton button = new JButton("Details");
    button.setBackground(text);
    button.setForeground(Color.WHITE);
    button.setFocusPainted(false);

    button.addActionListener(e -> {
        showJobDetails(company, job, salary, location);
    });

    JPanel footer = new JPanel(new BorderLayout());
    footer.setBackground(Color.WHITE);
    footer.add(pay, BorderLayout.NORTH);
    footer.add(place, BorderLayout.CENTER);
    footer.add(button, BorderLayout.EAST);

    card.add(details, BorderLayout.CENTER);
    card.add(footer, BorderLayout.SOUTH);

    return card;
}



private void showApplications() {

    content.removeAll();
    content.setLayout(new BorderLayout(0, 20));

    JLabel heading = new JLabel("My Applications");
    heading.setFont(new Font("Arial", Font.BOLD, 30));
    heading.setForeground(text);

    JLabel subtitle = new JLabel(
        "Track the jobs you have applied for."
    );

    JPanel top = new JPanel();
    top.setBackground(cream);
    top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));

    top.add(heading);
    top.add(Box.createVerticalStrut(8));
    top.add(subtitle);

    JPanel list = new JPanel();
    list.setBackground(cream);
    list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));

    String sql = "SELECT j.company, j.title, j.salary, "
            + "j.location, a.status "
            + "FROM applications a "
            + "JOIN jobs j ON a.job_id = j.id "
            + "WHERE a.student_email = ? "
            + "ORDER BY a.id DESC";

    try (java.sql.Connection con =
            DatabaseConnection.getConnection();

         java.sql.PreparedStatement ps =
            con.prepareStatement(sql)) {

        ps.setString(1, studentEmail);

        try (java.sql.ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                JPanel card = new JPanel();
                card.setBackground(Color.WHITE);
                card.setLayout(
                    new BoxLayout(card, BoxLayout.Y_AXIS)
                );

                card.setBorder(new CompoundBorder(
                    new LineBorder(lavender, 1, true),
                    new EmptyBorder(20, 25, 20, 25)
                ));

                card.setMaximumSize(
                    new Dimension(Integer.MAX_VALUE, 210)
                );

                card.setAlignmentX(Component.LEFT_ALIGNMENT);

                JLabel company = new JLabel(
                    rs.getString("company")
                );

                company.setFont(
                    new Font("Arial", Font.BOLD, 22)
                );

                company.setForeground(purple);

                JLabel job = new JLabel(
                    rs.getString("title")
                );

                job.setFont(
                    new Font("Arial", Font.BOLD, 17)
                );

                JLabel salary = new JLabel(
                    rs.getString("salary")
                );

                JLabel location = new JLabel(
                    rs.getString("location")
                );

                String currentStatus =
                    rs.getString("status");

                JLabel status = new JLabel(
                    "Status: " + currentStatus
                );

                status.setFont(
                    new Font("Arial", Font.BOLD, 15)
                );

                if ("Shortlisted".equalsIgnoreCase(
                        currentStatus)) {

                    status.setForeground(
                        new Color(30, 140, 80)
                    );

                } else if ("Rejected".equalsIgnoreCase(
                        currentStatus)) {

                    status.setForeground(Color.RED);

                } else {

                    status.setForeground(purple);
                }

                card.add(company);
                card.add(Box.createVerticalStrut(8));
                card.add(job);
                card.add(Box.createVerticalStrut(8));
                card.add(salary);
                card.add(Box.createVerticalStrut(5));
                card.add(location);
                card.add(Box.createVerticalStrut(15));
                card.add(status);

                list.add(card);
                list.add(Box.createVerticalStrut(15));
            }

            if (!found) {

                list.add(new JLabel(
                    "You haven't applied for any jobs yet."
                ));
            }
        }

    } catch (java.sql.SQLException e) {

        JOptionPane.showMessageDialog(this,
            "Unable to load applications: "
            + e.getMessage());
    }

    JScrollPane scroll = new JScrollPane(list);
    scroll.setBorder(null);
    scroll.getViewport().setBackground(cream);

    content.add(top, BorderLayout.NORTH);
    content.add(scroll, BorderLayout.CENTER);

    refresh();
}


    private void addSimplePage(String title, String description) {
        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(text);

        JLabel details = new JLabel("<html>" + description + "</html>");
        details.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel page = new JPanel();
        page.setBackground(Color.WHITE);
        page.setLayout(new BoxLayout(page, BoxLayout.Y_AXIS));
        page.setBorder(new EmptyBorder(30, 30, 30, 30));
        page.add(heading);
        page.add(Box.createVerticalStrut(20));
        page.add(details);

        content.add(page, BorderLayout.CENTER);
        refresh();
    }

    private void refresh() {
        content.revalidate();
        content.repaint();
    }

private void showJobDetails(String company, String job,
        String salary, String location) {

    JDialog dialog = new JDialog(this, "Job Details", true);
    dialog.setSize(650, 570);
    dialog.setLocationRelativeTo(this);
    dialog.setLayout(new BorderLayout());

    JPanel main = new JPanel();
    main.setBackground(Color.WHITE);
    main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
    main.setBorder(new EmptyBorder(25, 30, 25, 30));

    JLabel companyLabel = new JLabel(company);
    companyLabel.setFont(new Font("Arial", Font.BOLD, 17));
    companyLabel.setForeground(purple);

    JLabel title = new JLabel(job);
    title.setFont(new Font("Arial", Font.BOLD, 27));
    title.setForeground(text);

    JLabel salaryLabel = new JLabel("Salary: " + salary);
    JLabel locationLabel = new JLabel("Location: " + location);
    JLabel typeLabel = new JLabel("Job Type: Full Time");

    salaryLabel.setFont(new Font("Arial", Font.PLAIN, 15));
    locationLabel.setFont(new Font("Arial", Font.PLAIN, 15));
    typeLabel.setFont(new Font("Arial", Font.PLAIN, 15));

    JLabel descriptionHeading = new JLabel("Job Description");
    descriptionHeading.setFont(new Font("Arial", Font.BOLD, 19));

    JTextArea description = new JTextArea(
        "We are looking for a motivated candidate to join "
        + company + " as a " + job + ".\n\n"
        + "The selected candidate will work with the team "
        + "to develop solutions, complete assigned tasks "
        + "and contribute to company projects."
    );

    description.setFont(new Font("Arial", Font.PLAIN, 14));
    description.setLineWrap(true);
    description.setWrapStyleWord(true);
    description.setEditable(false);
    description.setBackground(Color.WHITE);

    JLabel responsibilities = new JLabel("Responsibilities");
    responsibilities.setFont(new Font("Arial", Font.BOLD, 19));

    JLabel responsibilityList = new JLabel(
        "<html>• Complete assigned projects<br><br>"
        + "• Work with team members<br><br>"
        + "• Solve technical problems<br><br>"
        + "• Prepare project reports</html>"
    );

    responsibilityList.setFont(new Font("Arial", Font.PLAIN, 14));

    JLabel skills = new JLabel("Required Skills");
    skills.setFont(new Font("Arial", Font.BOLD, 19));

    JLabel skillList = new JLabel(
        "<html>• Communication Skills<br><br>"
        + "• Problem Solving<br><br>"
        + "• Basic Technical Knowledge<br><br>"
        + "• Teamwork</html>"
    );

    skillList.setFont(new Font("Arial", Font.PLAIN, 14));

    JButton apply = new JButton("Apply Now");
    apply.setFont(new Font("Arial", Font.BOLD, 16));
    apply.setBackground(purple);
    apply.setForeground(Color.WHITE);
    apply.setFocusPainted(false);

    apply.addActionListener(e -> {

        try {

            ApplicationDAO.apply(
                studentEmail, company, job);

            applications.add(
                company + " | " + job + " | "
                + salary + " | " + location);

            JOptionPane.showMessageDialog(dialog,
                "Application submitted successfully!");

            dialog.dispose();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(dialog,
                "Application failed: " + ex.getMessage());
        }
    });

    main.add(companyLabel);
    main.add(Box.createVerticalStrut(10));
    main.add(title);
    main.add(Box.createVerticalStrut(15));
    main.add(salaryLabel);
    main.add(Box.createVerticalStrut(8));
    main.add(locationLabel);
    main.add(Box.createVerticalStrut(8));
    main.add(typeLabel);
    main.add(Box.createVerticalStrut(22));
    main.add(descriptionHeading);
    main.add(Box.createVerticalStrut(10));
    main.add(description);
    main.add(Box.createVerticalStrut(20));
    main.add(responsibilities);
    main.add(Box.createVerticalStrut(10));
    main.add(responsibilityList);
    main.add(Box.createVerticalStrut(20));
    main.add(skills);
    main.add(Box.createVerticalStrut(10));
    main.add(skillList);
    main.add(Box.createVerticalStrut(20));
    main.add(apply);

    JScrollPane scroll = new JScrollPane(main);
    scroll.setBorder(null);

    dialog.add(scroll, BorderLayout.CENTER);
    dialog.setVisible(true);
}

}