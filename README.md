# Java GUI
 
A collection of small JavaFX desktop apps built with the MVC pattern, growing from in-memory logic to database-backed apps.
 
## Projects
 
| Folder | App | Description |
|--------|-----|-------------|
| `GUI` | Dictionary, Currency Converter, Pet | Three small JavaFX apps: add and look up words, convert currencies, and a pet that follows the mouse (`java6_1`–`java6_3`) |
| `GUI2` | Notebook | Create and store notes, with the layout defined in FXML (`java6_4`) |
| `GUI3` | Currency Converter + MariaDB | Loads currencies and rates from a MariaDB database using JDBC and a DAO (`java7_2`) |
| `GUI4` | Currency Converter + JPA | Same converter using JPA/Hibernate entities (`java7_3`) |
 
## Tech Stack
 
- Java 17 (`GUI`, `GUI2`) / Java 25 (`GUI3`, `GUI4`)
- JavaFX 20/21
- Maven
- MariaDB, JDBC, Hibernate 6 / Jakarta Persistence (`GUI3`, `GUI4`)
## Running
 
Each folder is a separate Maven project. Open one in IntelliJ IDEA, or run its `Main` class with the JavaFX Maven plugin or your IDE.
 
## Database Setup (`GUI3`, `GUI4`)
 
The converter apps expect a local MariaDB database:
 
- URL: `jdbc:mariadb://localhost:3306/currency`
- Table: `currencies` with `abbreviation` and `rate` columns
- Credentials are set in `MariaDbConnection.java` (`GUI3`) and `persistence.xml` (`GUI4`, currently commented out). Change them to match your setup.
## Structure
 
Each app follows MVC:
 
```
Model/        data and logic
View/         JavaFX UI
Controller/   connects view and model
```
 
