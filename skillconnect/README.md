# SkillConnect — Online Training Portal

A full-stack capstone project for browsing training courses and enrolling as a student. It uses a React frontend, three Java Spring Boot REST microservices, MySQL, Spring Data JPA, JWT authentication, role-based access, and JUnit/Mockito tests.

## 1. What is included

- `frontend/` — React + Vite user interface.
- `backend/auth-service/` — registration, login, JWT generation, STUDENT/ADMIN roles (port 8083).
- `backend/course-service/` — course listing, search and admin course management (port 8081).
- `backend/enrollment-service/` — student course enrollment (port 8082).
- `database/` — SQL scripts to create the databases and insert sample data.

The services communicate using REST APIs. Each backend service uses its own MySQL database/schema.

## 2. Software you must install

Install these before running the project:

1. **Java JDK 17 or newer** — verify with `java -version`.
2. **Maven 3.9 or newer** — verify with `mvn -version`.
3. **Node.js 20 or newer (npm included)** — verify with `node -v` and `npm -v`.
4. **MySQL 8 or newer** — make sure the MySQL server is running. MySQL Workbench is optional but helpful.
5. **A code editor** such as VS Code or IntelliJ IDEA (optional, but recommended).

You need an internet connection the first time Maven and npm download project dependencies.

## 3. Extract and open the project

1. Download `SkillConnect-Capstone.zip`.
2. Extract it. You should see a folder named `skillconnect`.
3. Open that `skillconnect` folder in your terminal or code editor.
4. Keep the folder structure unchanged; the commands below assume this layout.

## 4. Create the MySQL databases

1. Start the MySQL server.
2. Open MySQL Workbench or the MySQL command-line client and connect to your local server.
3. Run the complete script `database/create-databases.sql`.
4. The script creates these databases:
   - `skillconnect_users`
   - `skillconnect_courses`
   - `skillconnect_enrollments`

The application uses local MySQL defaults shown below. If your MySQL username or password is different, set the environment variables before starting each backend service.

| Setting | Default value |
|---|---|
| MySQL host | `localhost` |
| MySQL port | `3306` |
| MySQL username | `root` |
| MySQL password | `root` |
| Auth service | `http://localhost:8083` |
| Course service | `http://localhost:8081` |
| Enrollment service | `http://localhost:8082` |
| Frontend | `http://localhost:5173` |

**Important:** If your MySQL root password is not `root`, configure `DB_USER` and `DB_PASSWORD` in the terminal before launching each service. All three services must use the same MySQL credentials. The same `JWT_SECRET` must also be used by all three services.

Environment variables supported by the backend:

- `DB_HOST` (default `localhost`)
- `DB_PORT` (default `3306`)
- `DB_USER` (default `root`)
- `DB_PASSWORD` (default `root`)
- `JWT_SECRET` (local development default is configured in the project)
- `COURSE_SERVICE_URL` (default `http://localhost:8081`, used by Enrollment Service)

Do not use the sample JWT secret or sample database credentials for a public/production deployment.

## 5. Add sample data and administrator account

Run the SQL scripts using MySQL Workbench or the MySQL command-line client:

1. Run `database/seed-admin.sql` to insert the sample administrator into `skillconnect_users`.
2. Run `database/sample-courses.sql` to insert sample courses into `skillconnect_courses`.

The sample admin login is:

- Email: `admin@skillconnect.com`
- Password: `Admin@123`

Students can create their own accounts from the registration screen. Public registration creates a STUDENT account; it does not allow users to register themselves as ADMIN.

## 6. Start the backend (keep three terminals open)

Run each command from the extracted `skillconnect` project directory. Do not close these terminals while using the application.

**Terminal 1 — Course Service**

```bash
cd backend/course-service
mvn spring-boot:run
```

**Terminal 2 — Auth Service**

```bash
cd backend/auth-service
mvn spring-boot:run
```

**Terminal 3 — Enrollment Service**

```bash
cd backend/enrollment-service
mvn spring-boot:run
```

Wait for each service to finish starting. Enrollment Service calls Course Service, so start Course Service first. The first Maven run can take several minutes while dependencies are downloaded.

## 7. Start the React frontend

Open a fourth terminal from the project root:

```bash
cd frontend
npm install
```

Create the local environment file:

- macOS/Linux: `cp .env.example .env`
- Windows PowerShell: `Copy-Item .env.example .env`

Then start the frontend:

```bash
npm run dev
```

Open **http://localhost:5173** in your browser.

## 8. How to use the application

1. Register a new student account, or sign in with the sample administrator account.
2. Browse and search the available courses.
3. Sign in as a student to enroll in a course and view your enrollments.
4. Sign in as the administrator to create, edit, or delete courses.
5. Use the logout option to end the current session.

## 9. Run the automated backend tests

From the project root, run each command in a separate terminal or one after another:

```bash
cd backend/auth-service && mvn test
cd ../course-service && mvn test
cd ../enrollment-service && mvn test
```

These are the included JUnit 5/Mockito unit tests. They do not replace a full end-to-end test against a running MySQL instance.

## 10. API overview

All backend APIs use the `/api` prefix.

### Auth Service — `http://localhost:8083`

| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| POST | `/api/auth/register` | Public | Register a STUDENT |
| POST | `/api/auth/login` | Public | Login and receive a JWT |

### Course Service — `http://localhost:8081`

| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| GET | `/api/courses` | Public | List courses; supports `query` and `category` filters |
| GET | `/api/courses/{id}` | Public | Get course details |
| GET | `/api/courses/search?query=java` | Public | Search courses |
| POST | `/api/courses` | ADMIN | Create a course |
| PUT | `/api/courses/{id}` | ADMIN | Update a course |
| DELETE | `/api/courses/{id}` | ADMIN | Delete a course |

Course fields: `title`, `category`, `description`, `duration`, `trainer`, `fee`.

### Enrollment Service — `http://localhost:8082`

| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| POST | `/api/enrollments` | STUDENT | Enroll the logged-in student |
| GET | `/api/enrollments/student/{studentId}` | Same student or ADMIN | View a student's enrollments |

Enrollment request body:

```json
{ "courseId": 1 }
```

The student identity is read from the verified JWT, not accepted from the request body.

## 11. Troubleshooting

- **`Communications link failure` / connection refused:** Start MySQL and confirm it listens on port `3306`.
- **`Access denied for user 'root'`:** Your MySQL password differs from the sample. Set `DB_USER` and `DB_PASSWORD` correctly in each backend terminal.
- **`Unknown database`:** Run `database/create-databases.sql` and confirm all three database names exist.
- **Port already in use:** Stop the other process using port `8081`, `8082`, `8083`, or `5173`, or change the relevant application configuration.
- **`mvn` or `java` not found:** Install JDK 17+ and Maven, then reopen the terminal and check the versions.
- **`npm` not found:** Install Node.js 20+ and reopen the terminal.
- **Frontend cannot reach the backend:** Confirm all three backend services are running and check the frontend `.env` file and API base URLs.
- **Enrollment fails:** Confirm Course Service is running and that the course ID exists in the course database.

## 12. Security and project limitations

This is an educational capstone project intended for local demonstration. Passwords are BCrypt-hashed and JWTs are validated by the backend services. Before any real deployment, configure strong private secrets, use HTTPS, restrict database access, review authorization and CORS settings, and perform a security review. Do not expose the sample administrator credentials or development secrets on a public server.

The project is not packaged with Docker/Kubernetes and does not include payment, email/SMS, Kafka, service discovery, or distributed tracing.

## 13. Project structure

```text
skillconnect/
├── backend/
│   ├── auth-service/
│   ├── course-service/
│   └── enrollment-service/
├── frontend/
├── database/
│   ├── create-databases.sql
│   ├── seed-admin.sql
│   └── sample-courses.sql
└── README.md
```

---

**Need help?** If startup fails, share the exact terminal error message and mention which step you were following.
