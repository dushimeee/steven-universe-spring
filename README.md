# Steven Universe Spring — Task 1

A Spring Boot web application themed around the *Steven Universe* animated series, built as **Task 1** of the Spring Framework Apps

The app demonstrates the fundamentals of **Spring MVC**: routing HTTP requests to controller methods, returning plain data via `@ResponseBody`, and rendering **Thymeleaf** HTML templates with dynamic data passed through `Model` attributes and URL query parameters.

---

## 📷 Screenshots

### Plain text endpoint — `GET /`
![Home endpoint](docs/screenshots/01-home-endpoint.png)

### Greeting page (default) — `GET /greeting`
![Greeting page default](docs/screenshots/02-greeting-default.png)

### Greeting page with parameter — `GET /greeting?name=Onion`
![Greeting with name parameter](docs/screenshots/03-greeting-with-name.png)

---

## 🛠️ Tech Stack

| Component | Version |
|-----------|---------|
| Java | 26 |
| Spring Boot | 4.0.6 |
| Build tool | Maven |
| Template engine | Thymeleaf |
| Embedded server | Apache Tomcat (Spring Boot default) |

**Dependencies** (declared in `pom.xml`):
- `spring-boot-starter-web` — Spring MVC + embedded Tomcat for serving HTTP
- `spring-boot-starter-thymeleaf` — Thymeleaf template engine for the view layer
- `lombok` — boilerplate reduction utility (declared for future use)

---

## 📁 Project Structure

```
steven-universe-spring/
├── pom.xml                                              # Maven project descriptor
├── .gitignore                                           # Files excluded from git
├── README.md                                            # This file
├── mvnw, mvnw.cmd                                       # Maven Wrapper scripts
└── src/main/
    ├── java/pl/edu/vistula/steven_universe_spring/
    │   ├── StevenUniverseSpringApplication.java         # Main entry point (@SpringBootApplication)
    │   └── controller/
    │       └── HelloController.java                     # HTTP request handler
    └── resources/
        ├── application.properties                       # Spring config (empty by default)
        ├── static/images/                               # Static character images
        │   ├── steven.png      ├── pearl.png
        │   ├── garnet.png      ├── rupphire.png
        │   ├── amethyst.png    ├── connie.png
        │   ├── peridot.png     ├── lapis.png
        │   ├── bismuth.png     ├── lion.png
        │   └── onion.png
        └── templates/
            └── greeting.html                            # Thymeleaf view template
```

---

## ▶️ Running the Application

### Option 1 — IntelliJ IDEA (recommended)
1. Open the project folder in IntelliJ via **File → Open**
2. Wait for Maven to download dependencies on first import
3. Open `StevenUniverseSpringApplication.java`
4. Click the green ▶ arrow next to the `public class` declaration
5. The app starts on **http://localhost:8080**

### Option 2 — Command line (requires Java on PATH)
```bash
# macOS / Linux
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

To stop the application, click the red ⬛ stop button in IntelliJ's Run window, or press `Ctrl+C` in the terminal.

---

## 🌐 Endpoints (Use Cases)

### 1. `GET /` — Plain text greeting (REST-style response)

Returns a plain text greeting written directly into the HTTP response body.

| Attribute | Value |
|-----------|-------|
| **HTTP Method** | `GET` |
| **Path** | `/` |
| **Query parameters** | None |
| **Response Content-Type** | `text/plain;charset=UTF-8` |
| **Status code** | `200 OK` |

**Example request:**
```
http://localhost:8080
```

**Example response (body):**
```
We are the Crystal Gems! Welcome to my first Steven Universe Spring controller. ⭐
```

**How it works:** The `hello()` method in `HelloController` is annotated with `@ResponseBody`, which tells Spring to serialize the returned `String` directly into the response body, instead of treating it as a view name to resolve via Thymeleaf.

---

### 2. `GET /greeting` — Themed HTML page (MVC pattern with Thymeleaf)

Renders the `greeting.html` Thymeleaf template — a personalized greeting headline plus a grid of all Steven Universe cast members.

| Attribute | Value |
|-----------|-------|
| **HTTP Method** | `GET` |
| **Path** | `/greeting` |
| **Query parameters** | `name` *(optional, type `String`, default `"friend"`)* |
| **Response Content-Type** | `text/html;charset=UTF-8` |
| **Status code** | `200 OK` |

**Example requests:**
- `http://localhost:8080/greeting` — uses default name `"friend"`
- `http://localhost:8080/greeting?name=Steven`
- `http://localhost:8080/greeting?name=Garnet`
- `http://localhost:8080/greeting?name=Vistula`

**Example response:** Fully-rendered HTML page containing:
- An `<h1>` heading: `Hey there, <name>! ⭐`
- An intro paragraph describing the Crystal Gems
- A responsive grid of 11 character cards, each showing the character's image and name

**How it works:**
1. The `greeting()` method accepts the `name` query parameter via `@RequestParam`
2. The value is added to a `Model` attribute called `"name"`
3. The method returns the string `"greeting"`, which Spring resolves to `src/main/resources/templates/greeting.html`
4. Thymeleaf evaluates the `${name}` expression in the template and substitutes the model attribute value

---

## 🧠 Key Spring Concepts (Defense Notes)

### `@Controller` vs `@RestController`
- **`@RestController`** is `@Controller` + an implicit `@ResponseBody` on every method. Used for REST APIs where methods return raw data (JSON, plain text).
- **`@Controller`** is the original Spring MVC stereotype. Return values are interpreted as **view names** — strings that a template engine (Thymeleaf in our case) resolves to actual `.html` files.

This project uses `@Controller` because we want to render an HTML view for `/greeting`. To still return plain text from `/`, we mix patterns by applying `@ResponseBody` on the `hello()` method only.

### `@ResponseBody`
Overrides the default `@Controller` behaviour for the annotated method, telling Spring: "Don't treat my return value as a view name — write it directly into the HTTP response body." This is what allows us to mix REST-style and view-based endpoints inside the same controller class.

### `@GetMapping`
Maps an HTTP **GET** request at a given path to the annotated method. It is a specialization of `@RequestMapping(method = RequestMethod.GET)`.

### `@RequestParam`
Extracts a value from the URL query string. Useful attributes:
- `name` — the query parameter name to read (e.g. `name` reads `?name=...`)
- `required` — whether the parameter must be present (defaults to `true`)
- `defaultValue` — fallback value if the parameter is absent

### `Model`
A container Spring auto-injects into controller methods. Attributes added with `model.addAttribute(key, value)` are passed into the view, where Thymeleaf can read them with expressions like `${key}`.

### Thymeleaf
A server-side HTML template engine. It evaluates expressions inside special `th:*` attributes on otherwise-normal HTML. Syntax used in this project:
- `xmlns:th="http://www.thymeleaf.org"` — XML namespace declaration that enables `th:*` attributes
- `th:text="'Hey there, ' + ${name} + '! ⭐'"` — replaces an element's text content with the evaluated expression
- `th:src="@{/images/steven.png}"` — generates a context-aware URL (the `@{...}` syntax) for serving static resources from `src/main/resources/static/`

### Static resources
Files placed under `src/main/resources/static/` are automatically served by Spring Boot at the root URL. For example, `static/images/steven.png` is reachable at `http://localhost:8080/images/steven.png`. No configuration required — this is a Spring Boot convention.

### `@SpringBootApplication`
The annotation on the main class (`StevenUniverseSpringApplication`) combines three behaviors:
- `@Configuration` — marks the class as a source of Spring bean definitions
- `@EnableAutoConfiguration` — Spring Boot tries to auto-configure beans based on classpath contents (e.g. seeing Tomcat → wires it up)
- `@ComponentScan` — scans for `@Component`, `@Controller`, `@Service`, `@Repository` etc. in this class's package and below. This is why `HelloController` (located in a subpackage `controller`) is automatically picked up.

---

## 📜 .gitignore

The `.gitignore` (generated by Spring Initializr) excludes:
- IntelliJ project metadata (`.idea/`, `*.iml`)
- Maven build output (`target/`)
- OS-specific clutter (`.DS_Store`, `Thumbs.db`)
- Logs and IDE caches

This ensures the repository only contains source code and configuration — anyone cloning the repo will have everything they need, and nothing they don't.

---

## 👤 Cleonide Dushime

Cleonide Dushime  — **Spring Framework Apps** 
Student ID: 70871, Task 1


