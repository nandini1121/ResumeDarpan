<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*" %>

<%!
    private String escape(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;");
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>ResumeDarpan - Jobs</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #faf8ff;
            margin: 0;
            color: #37354b;
        }

        .header {
            background: #efe9ff;
            padding: 25px 40px;
        }

        .header h1 {
            color: #704fb7;
            margin: 0;
        }

        .container {
            padding: 35px 40px;
        }

        .jobs {
            display: grid;
            grid-template-columns:
                repeat(auto-fit, minmax(260px, 1fr));
            gap: 25px;
        }

        .card {
            background: white;
            padding: 12px;
            border-radius: 18px;
            border: 1px solid #e4dfeb;
        }

        .details {
            background: #ffe6d3;
            padding: 25px;
            border-radius: 12px;
        }

        .card:nth-child(2n) .details {
            background: #daf6ed;
        }

        .card:nth-child(3n) .details {
            background: #efe9ff;
        }

        .company {
            font-size: 16px;
        }

        .salary {
            font-weight: bold;
            padding: 10px;
        }

        .location {
            color: #777;
            padding: 0 10px 10px;
        }
    </style>
</head>

<body>

    <div class="header">
        <h1>ResumeDarpan</h1>
        <p>Student Job Portal</p>
    </div>

    <div class="container">

        <h1>Explore Available Jobs</h1>
        <p>Discover your next career opportunity.</p>

        <div class="jobs">

        <%
            List<Map<String, String>> jobs =
                (List<Map<String, String>>)
                request.getAttribute("jobs");

            if (jobs != null && !jobs.isEmpty()) {

                for (Map<String, String> job : jobs) {
        %>

            <div class="card">

                <div class="details">

                    <p>Available Opportunity</p>

                    <p class="company">
                        <%= escape(job.get("company")) %>
                    </p>

                    <h2>
                        <%= escape(job.get("title")) %>
                    </h2>

                </div>

                <p class="salary">
                    <%= escape(job.get("salary")) %>
                </p>

                <p class="location">
                    <%= escape(job.get("location")) %>
                </p>

            </div>

        <%
                }
            } else {
        %>

            <p>No jobs available currently.</p>

        <%
            }
        %>

        </div>
    </div>

</body>
</html>