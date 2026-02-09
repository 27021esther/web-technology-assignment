# Web Technology Assignments - Servlets

Java Servlet based web application with two practical assignments on form handling and HTTP redirects.

## Project Overview

This project implements two Servlet assignments:
1. **Login Servlet** - User authentication with password strength validation
2. **Redirect Servlet** - HTTP redirect functionality using sendRedirect()

## Project Structure

```
web technology assignment/
├── WebContent/
│   ├── WEB-INF/
│   │   └── web.xml
│   ├── index.html
│   ├── Login.html
│   └── Redirect.html
└── src/
    ├── LoginServlet.java
    └── RedirectServlet.java
```

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- Apache Tomcat 9 or higher
- Web browser

## Installation & Setup

### 1. Compile the Servlets

```bash
cd "c:\Users\user\Downloads\web technology assignment"
javac -cp %CATALINA_HOME%\lib\servlet-api.jar -d WebContent\WEB-INF\classes src\*.java
```

Create the `classes` directory if it doesn't exist:
```bash
mkdir WebContent\WEB-INF\classes
```

### 2. Deploy to Tomcat

Copy the entire `WebContent` folder to:
```
%CATALINA_HOME%\webapps\servletassignments\
```

### 3. Access the Application

Open your browser and navigate to:
```
http://localhost:8080/servletassignments/index.html
```

## Assignment Details

### Assignment 1: Login Servlet

**Location:** `http://localhost:8080/servletassignments/Login.html`

**Description:**
Login form with username and password validation.

**Features:**
- Username input field
- Password input field
- Server-side password strength validation

**Logic:**
- If password length < 8: Display `Hello <username>, your password is weak. Try a strong one.`
- If password length ≥ 8: Display `Welcome <username>`

**Files:**
- `WebContent/Login.html` - Login form
- `src/LoginServlet.java` - Server-side validation

**Test Cases:**
| Username | Password | Expected Output |
|----------|----------|------------------|
| john | pass | Hello john, your password is weak. Try a strong one. |
| john | Password123 | Welcome john |
| admin | test | Hello admin, your password is weak. Try a strong one. |
| admin | SecurePass2024 | Welcome admin |

### Assignment 2: Send Redirect

**Location:** `http://localhost:8080/servletassignments/Redirect.html`

**Description:**
Form that redirects user to Google Search with the entered query.

**Features:**
- Input field for search query
- Submit button
- Server-side redirect to Google

**Logic:**
- User enters search query
- Form submits to servlet
- Servlet uses `response.sendRedirect()` to redirect to Google Search
- Browser is redirected to: `https://www.google.com/search?q=<search_query>`

**Files:**
- `WebContent/Redirect.html` - Search form
- `src/RedirectServlet.java` - Redirect logic

**Test Cases:**
| Input Query | Redirects To |
|-------------|--------------|
| Java | https://www.google.com/search?q=Java |
| Servlets | https://www.google.com/search?q=Servlets |
| Web Technology | https://www.google.com/search?q=Web+Technology |

## Configuration

### web.xml Servlet Mappings

**LoginServlet:**
- URL Pattern: `/login`
- Form Action: `action="login" method="POST"`

**RedirectServlet:**
- URL Pattern: `/redirect`
- Form Action: `action="redirect" method="POST"`

## Browser Compatibility

- Chrome (latest)
- Firefox (latest)
- Safari (latest)
- Edge (latest)

## Notes

- All forms use POST method for secure data transmission
- Password validation is performed server-side for security
- URLs are properly encoded for redirect with special characters
- Responsive design compatible with desktop and mobile devices

## Troubleshooting

| Issue | Solution |
|-------|----------|
| 404 Error | Verify servlet mappings in web.xml and ensure classes are compiled in WEB-INF/classes |
| Class Not Found | Check classpath includes servlet-api.jar during compilation |
| Form Not Submitting | Verify form action matches URL pattern in web.xml |
| Redirect Not Working | Ensure query parameter is properly URL-encoded |

## Author

Web Technology Assignment - Servlet Implementation

---

**Last Updated:** February 2026
