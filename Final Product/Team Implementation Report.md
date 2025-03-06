# Team Implementation Report
## Technical Diagrams
 The database structure consists of multiple tables such as children, users, medication, growth, diaper_change, sleep, temperature, and food. These tables are interconnected, forming a relational database that enables smooth data retrieval and management.
### UML Diagram:

<img src="images/UML.png" alt="UML Diagram" width="1080" height="720"/>

## Technical Description
>  The ChildHealth web application is a Spring Boot-based system designed to help caregivers track essential child health data. It provides functionalities such as:

    Child Management: Add, edit, and delete child records.
    Diaper Change Tracking: Log diaper changes to monitor a child's health.
    Growth Tracking: Record height and weight changes over time.
    Medication Management: Add medications and create medication plans.
    Sleep Tracking: Record sleep patterns.
    Temperature Monitoring: Log body temperature readings.
    Food Logging: Track a child’s meal consumption.

> Code Structure
    
    The project follows the Model-View-Controller (MVC) pattern:

    Controllers: Handle API requests and manage the business logic.
    Models: Represent database entities (e.g., Child.java, Medication.java).
    Repositories: Use Spring Data JPA to interact with the database.


> Security

    The system includes basic authentication where users must enter the correct credentials to access the system. If the password is incorrect, access is denied.
### Code Snippet
<img src="images/addchild.png" alt="add child code" width="500" height="300"/>

> The first code snippet defines a Spring MVC controller handling child information. The showChild method (@GetMapping("/children/child_info")) retrieves a child's details using childService.getChild(id) and adds it to the model for rendering in the child_info.html template. The deleteChild method (@PostMapping("/children/child_info/delete")) retrieves the child entity and checks if it has an associated user before deleting it via childService.deleteChild(childId). If successful, it redirects to the user's child list; otherwise, it redirects to an error page.

<img src="images/medicationplan.png" alt="medication plan code" width="500" height="300"/>

> The second snippet shows a REST API controller (@RestController) managing medication plans. The addMedicationPlan method (@PostMapping("/add")) takes a MedicationPlan object from the request body, saves it via medicationPlanService.saveMedicationPlan(medicationPlan), and returns a success message. The getMedicationPlansByChildId method (@GetMapping("/child/{childId}")) retrieves a list of medication plans for a specific child using their childId, returning the data as a JSON response.

## Algorithms and Data Structures
### Data Structures Used
- Entity Classes: Each table in the database is mapped to a Java entity (e.g., Child.java, Growth.java).
- Lists and Maps: Used for storing API responses and handling data retrieval efficiently.
### Algorithm Analysis
> Since the system primarily performs CRUD (Create, Read, Update, Delete) operations, we can analyze their time complexity:
- Insertion (CREATE): O(1) – Adding a new record to the database is an instant operation.
- Retrieval (READ): O(n) – Fetching records depends on the number of entries in the database. Using indexes can optimize this.
- Updating (UPDATE): O(n) – Updating records involves searching for a specific record, modifying it, and saving it.
- Deletion (DELETE): O(n) – Deleting a record requires locating it first, which is linear in worst-case scenarios.
> In the Medication Plan, sorting functions might be applied to order medications by date, which has a time complexity of O(n log n).
## Imported Libraries
> The project includes several third-party libraries:

    Spring Boot Starter Web – Enables building RESTful APIs.
    Spring Data JPA – Manages database interactions.
    Thymeleaf – Renders dynamic HTML templates.
    Spring Security – Provides user authentication.
    MySQL Driver – Handles database connections.

> These libraries improve efficiency and reduce development time by handling common functionalities like security, database access, and UI rendering.
## Known Issues
>So far, the project runs smoothly, but a few potential challenges include:

    Data Validation Issues – If user inputs are not properly validated, incorrect values (e.g., age=250) may be stored in the database.
    Workaround: Implement stricter validation in the backend (e.g., using @Valid and @NotNull).

    Scaling the Database – As the number of child records increases, performance may degrade.
    Workaround: Optimize database queries and consider indexing frequently accessed fields.