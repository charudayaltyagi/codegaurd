CodeGuard Mini is a lightweight, beginner-friendly Java code review tool built with Spring Boot. 
It helps developers identify common coding issues by applying simple rule-based checks to Java snippets submitted through a web interface.


Live Demo: Try CodeGuard Mini
CodeGuard Mini is an educational project, not a comprehensive static analysis or security auditing tool. 
Its warnings are suggestions and may contain false positives or miss issues.

Features
- Review Java snippets directly from a browser.
- Flag potentially hardcoded passwords or API keys.
- Detect leftover System.out.println() statements used for debugging.
- Identify potentially missing null or empty-input checks.
- Display review summaries and warnings.
- View recent reviews stored in an in-memory history.
- Run locally or deploy using Docker.
Tech Stack
Layer	Technology
Backend	Java 17, Spring Boot 4.2.1
Frontend	HTML, CSS, JavaScript
Build Tool	Maven
History Storage	In-memory storage
Containerization	Docker
Deployment	Render

1. Paste a Java code snippet into the web interface.
2. Submit the snippet for review.
3. The Spring Boot backend applies its local checking rules.
4. The interface displays a summary and any warnings.
5. Recent reviews remain available in memory until the application restarts.
Getting Started
Prerequisites
- Java Development Kit (JDK) 17 or newer
- Apache Maven
- Docker (optional, for containerized execution)
Run Locally
From the project root, build the application:
mvn clean package
Start the generated JAR:
java -jar target/codeguard-mini-0.0.1-SNAPSHOT.jar
Open the application in your browser:

http://localhost:8080

To use a different port on macOS or Linux:
PORT=8000 java -jar target/codeguard-mini-0.0.1-SNAPSHOT.jar
On Windows PowerShell:
$env:PORT = "8000"
java -jar target/codeguard-mini-0.0.1-SNAPSHOT.jar
Run with Docker
Build the Docker image:
docker build -t codeguard-mini .
Start the container:
docker run --rm -p 8080:8080 codeguard-mini
Visit http://localhost:8080.
API Reference
Method	Endpoint	Description
POST	/api/review	Review a Java snippet and return its findings.
GET	/api/history	Retrieve recent reviews.
Review a Java Snippet
Endpoint: POST /api/review

Content-Type: application/json

Example request body:
{
  "code": "System.out.println(\"Hello\");"
}
Example cURL request (macOS/Linux):
curl -X POST http://localhost:8080/api/review \
  -H 'Content-Type: application/json' \
  -d '{"code":"System.out.println(\"Hello\");"}'
The review returns a summary and warnings based on the configured checks.
Retrieve Review History
Endpoint: GET /api/history
curl http://localhost:8080/api/history
History is stored in memory and is cleared when the application restarts. No persistent database is required.
Example Snippet
Try reviewing this sample code:
public class Example {
    public static void main(String[] args) {
        String password = "example-password";
        System.out.println("Debug message");
    }

    public static int getLength(String input) {
        return input.length();
    }
}
Depending on the implemented rules, this snippet may trigger warnings for a potentially hardcoded password, debug output, and a missing null check.
Deployment
The project includes a multi-stage Dockerfile that builds the Maven application and packages the generated JAR into a Java runtime container for deployment on Render.

Deployed application: https://codegaurd-j9ry.onrender.com

Limitations
- Checks are based on a limited set of rules and do not guarantee code correctness or security.
- Review history is not persisted across application restarts.
- The tool is intended for quick educational feedback, not production-grade security analysis.
- Avoid submitting confidential source code, real passwords, or API keys to the public deployment.
Future Improvements
Potential enhancements include:
- Additional Java code quality and security checks.
- AST-based analysis for more accurate findings.
- Severity levels and suggested fixes.
- Persistent review history.
- Automated unit and integration tests for detection rules.
