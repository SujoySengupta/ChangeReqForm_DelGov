# ChangeReqForm_DelGov

_A web-based Change Request & Specification Management tool built during my internship with the **Delhi e‑Governance Society (DEGS)**, Government of NCT of Delhi._

## 📌 Overview
**ChangeReqForm_DelGov** streamlines the process of submitting, tracking, and managing change requests for government IT systems. Built with a focus on **usability**, **security**, and **clear workflows**, it ensures transparency and efficiency in civic technology operations.

## 🎯 Key Features
- **Secure Login System** – Role-based access for administrators, reviewers, and requestors  
- **Request Submission Workflow** – Guided form for raising change requests with validation  
- **Review & Approval Pipeline** – Status tracking for each request from submission to closure  
- **Specification Upload** – Attach supporting documents and technical specifications  
- **Responsive UI** – Optimized for both desktop and mobile  
- **Java + JSP + Servlet Architecture** – Backed by a modular and maintainable codebase  

## 🛠 Tech Stack
| Technology     | Purpose |
|----------------|---------|
| **Java (JSP/Servlets)** | Core application logic |
| **CSS**        | Styling and layout |
| **Maven**      | Build automation |
| **Tomcat**     | Application server |
| **MySQL** | Backend database (configurable) |

## 📂 Project Structure
```
ChangeReqForm_DelGov/
├── build/         # Compiled build files
├── src/           # Application source code
│   ├── com/       # Java packages
│   ├── java/
│   └── main/
├── classes/       # Compiled Java classes
├── target/        # Maven target build
├── export/        # Exported files & configurations
├── pom.xml        # Maven project descriptor
└── README.md
```

## 🚀 Getting Started
### Prerequisites
- Java 8 or higher  
- Apache Tomcat 8+  
- Maven 3.6+  
- MySQL  

### Installation
1. **Clone the repository**
   ```bash
   git clone https://github.com/SujoySengupta/ChangeReqForm_DelGov.git
   ```
2. **Configure Database**
   - Create a schema in MySQL/Oracle
   - Update DB credentials in `src/main/...` config files
3. **Build the Project**
   ```bash
   mvn clean package
   ```
4. **Deploy on Tomcat**
   - Copy the generated `.war` file from `target/` to Tomcat's `webapps` folder
5. **Access the Application**
   - Go to `http://localhost:8080/ChangeReqForm_DelGov`

## 🌟 Impact
This application was implemented as part of a real-world **e‑governance** initiative to enhance operational efficiency, ensuring that change requests are **traceable**, **reviewable**, and **actionable**—aligning with the vision of transparent and accountable government systems.

## 📄 License
This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.
