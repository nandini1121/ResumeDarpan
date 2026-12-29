package main;

import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;

public class ResumeScreening {

    public static String screenResume(String resumeText) {

        String text = resumeText.toLowerCase(Locale.ROOT);

        String[] skills = {
            "Java", "Python", "SQL", "HTML",
            "CSS", "JavaScript", "JDBC",
            "Communication", "Teamwork", "Git"
        };

        ArrayList<String> detected = new ArrayList<>();
        ArrayList<String> missing = new ArrayList<>();

        for (String skill : skills) {

            if (Pattern.compile("\\b" +
                skill.toLowerCase(Locale.ROOT) + "\\b")
                .matcher(text).find()) {

                detected.add(skill);

            } else {

                missing.add(skill);
            }
        }

        int score = detected.size() * 100 / skills.length;

        return "RESUME SCREENING RESULTS\n\n"
            + "Skill Match Score: " + score + "%\n\n"
            + "Detected Skills:\n"
            + String.join(", ", detected)
            + "\n\nMissing Skills:\n"
            + String.join(", ", missing);
    }
}