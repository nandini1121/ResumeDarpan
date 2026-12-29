# ResumeDarpan

### Resume Screening and Job Matching System

ResumeDarpan is a Java-based recruitment platform designed to simplify resume screening, job discovery and candidate selection. It connects students and recruiters through dedicated dashboards and integrates desktop and web technologies.

## Features

### Student Module
- User registration and login
- PDF resume upload and text extraction
- Skill-based resume screening
- Recommended jobs
- Job details and applications
- Application status tracking

### Recruiter Module
- Recruiter dashboard
- Job posting and management
- Candidate application management
- Resume viewing
- Candidate shortlisting and rejection

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Java Swing and AWT | Graphical user interface |
| JDBC | Database connectivity |
| MySQL | Database management |
| Socket Programming | Client-server resume screening |
| Java Servlet | Web backend |
| JSP | Dynamic web pages |
| Apache Tomcat | Web application server |
| Apache PDFBox | PDF resume text extraction |
| Maven | Dependency management |
| Eclipse IDE | Development environment |

## System Architecture

- Presentation Layer: Java Swing and JSP
- Application Layer: Java and Servlets
- Communication Layer: Socket Programming
- Database Layer: JDBC and MySQL

## Project Structure

- ResumeDarpan — Desktop application
- ResumeDarpanWeb — Servlet and JSP web application

## How to Run

1. Clone or download the repository.
2. Import the projects into Eclipse IDE.
3. Configure the MySQL database named `resumedarpan` with the required tables.
4. Configure your local database credentials in `DatabaseConnection.java` and `JobServlet.java`.
5. Run `ScreeningServer.java`.
6. Run `ResumeDarpan.java`.
7. Configure Apache Tomcat 9 and deploy the web application.
8. Access the web portal at `http://localhost:8080/ResumeDarpanWeb/jobs`.

Database credentials are intentionally replaced with placeholders for security. The database schema must be configured separately.

## Future Enhancements

- Advanced NLP-based resume analysis
- Improved job recommendation algorithms
- Email notifications
- Enhanced security
- Responsive web interface

## Developer

**Nandini Chauhan**

B.Tech — Computer Science and Engineering

GitHub: [nandini1121](https://github.com/nandini1121)

---

Developed as an academic Advanced Java project demonstrating the integration of GUI development, database connectivity, network programming and web technologies.
