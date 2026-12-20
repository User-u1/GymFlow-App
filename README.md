# GymFlow – Gym Management System

## 1. Project Overview

GymFlow is a desktop-based Gym Management System developed using **Java and JavaFX**. The application provides a graphical interface that allows gym staff to manage members, trainers, fitness classes, bookings and workout records.

The main aim of the project is to make everyday gym management tasks easier by keeping information organised and providing a central place to manage gym activities.

The application uses a structured design that separates the user interface, business logic, data models and file storage. Information is saved in local text files, allowing records to remain available when the application is closed and reopened.

## 2. Main Features

### Dashboard

- Provides the main navigation area of the application.
- Displays an overview of important gym information.
- Gives access to the different management sections.

### Member Management

- Add new gym members.
- View existing member records.
- Update member information.
- Delete members when they have no existing bookings or recorded workouts.
- Validate member information before saving.

### Trainer Management

- Add, view, update and delete trainer records.
- Manage trainer information and specialisations.
- Prevent trainers from being deleted while they are assigned to fitness classes.

### Fitness Class Management

- Create and manage fitness classes.
- View available classes and their details.
- Update class information.
- Delete classes when they have no existing bookings.
- Manage class capacity and trainer assignments.

### Booking Management

- Create bookings for gym members.
- View existing bookings.
- Remove bookings when necessary.
- Check that the selected member and fitness class exist.
- Prevent duplicate bookings.
- Check that a class has available capacity.

### Workout Management

- Record workouts for gym members.
- Support two workout types:
  - **Strength workouts**
  - **Cardio workouts**
- View, search, update and delete workout records.
- Validate workout information before saving.

### Reports

- Display summary information about the gym.
- Show totals for members, trainers, classes and bookings.
- Display the total number of workouts.
- Separate strength and cardio workout totals.

## 3. Technologies Used

| Technology         | Purpose                                     |
| ------------------ | ------------------------------------------- |
| Java               | Main programming language                   |
| JavaFX             | Graphical user interface                    |
| FXML               | Layout and structure of application screens |
| CSS                | Styling the application interface           |
| File Handling      | Saving and loading application data         |
| Visual Studio Code | Development environment                     |

The project uses JavaFX SDK 21.0.13.1 in the current development configuration.

## 4. Project Structure

The project is organised into separate packages to make the code easier to understand, maintain and develop.

```text
GymFlow App/
│
├── data/
│   ├── bookings.txt
│   ├── classes.txt
│   ├── members.txt
│   ├── trainers.txt
│   └── workouts.txt
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       ├── Main.java
│       │       │
│       │       └── gymflow/
│       │           ├── controller/
│       │           ├── model/
│       │           ├── repository/
│       │           ├── service/
│       │           └── util/
│       │
│       └── resources/
│           ├── css/
│           │   └── style.css
│           │
│           └── fxml/
│               ├── bookings.fxml
│               ├── classes.fxml
│               ├── dashboard.fxml
│               ├── members.fxml
│               ├── reports.fxml
│               ├── trainers.fxml
│               └── workouts.fxml
│
├── .vscode/
├── .gitignore
└── README.md
```

## 5. Explanation of Packages

### Main Application – `com`

**Main.java**

The entry point of the application. It launches JavaFX, loads the dashboard FXML file and displays the main application window.

### Controller – `com.gymflow.controller`

Controllers connect the graphical interface with the application's functionality. They handle user interactions, button clicks, form submissions and table updates.

| Controller             | Responsibility                   |
| ---------------------- | -------------------------------- |
| BookingController      | Handles booking operations       |
| DashboardController    | Controls the main dashboard      |
| FitnessClassController | Handles fitness class operations |
| MemberController       | Handles member operations        |
| ReportsController      | Displays gym reports             |
| TrainerController      | Handles trainer operations       |
| WorkoutController      | Handles workout operations       |

### Model – `com.gymflow.model`

The model package contains the classes that represent the main entities used by the application.

- **Member:** Stores gym member information.
- **Trainer:** Stores trainer information.
- **FitnessClass:** Represents a fitness class.
- **Booking:** Represents a member's booking for a class.
- **Workout:** Base class for workout records.
- **StrengthWorkout:** Represents a strength-based workout.
- **CardioWorkout:** Represents a cardio-based workout.

The workout classes demonstrate object-oriented programming through inheritance and polymorphism.

### Repository – `com.gymflow.repository`

The repository package manages the storage and retrieval of information.

Each repository is responsible for a particular type of data:

- MemberRepository
- TrainerRepository
- FitnessClassRepository
- BookingRepository
- WorkoutRepository

Repositories load records from text files when required and save changes when information is added, updated or deleted.

### Service – `com.gymflow.service`

The service package contains the application's business logic and validation rules.

- **MemberService:** Validates member information and manages member-related rules.
- **TrainerService:** Manages trainer information and checks trainer assignments.
- **FitnessClassService:** Handles class rules, capacity and existing bookings.
- **BookingService:** Checks booking information, duplicate bookings and class availability.
- **WorkoutService:** Validates workout information and manages workout records.
- **ReportService:** Collects information used by the reports section.

### Utility – `com.gymflow.util`

Contains reusable methods used throughout the application.

- **DateUtil:** Handles date parsing and formatting using the DD-MM-YYYY format.
- **NavigationUtil:** Helps navigate between application screens.
- **ValidationUtil:** Provides reusable input validation methods.

## 6. User Interface

The graphical interface is built using JavaFX and FXML.

Each main section has its own FXML file, which defines the layout and controls displayed to the user.

The `style.css` file contains the styling used throughout the application, including colours, buttons, input fields, navigation elements and tables.

The controllers connect these FXML layouts to the Java functionality.

## 7. Data Storage and Persistence

GymFlow uses local text files to store application information.

The files are located inside the `data` folder:

| File         | Stored information    |
| ------------ | --------------------- |
| members.txt  | Gym member records    |
| trainers.txt | Trainer records       |
| classes.txt  | Fitness class records |
| bookings.txt | Booking records       |
| workouts.txt | Workout records       |

Records are stored using a separator-based format, with individual fields separated by the `|` character.

The repository classes are responsible for reading and writing these files.

This means that information is not lost when the application is closed, provided the data files are kept.

**Important:** The `data` folder should remain in the project directory when running the application because it contains the saved records.

## 8. Validation and Error Handling

The application includes validation to help prevent incorrect or inconsistent information from being saved.

Examples include:

- Checking that required fields are not empty.
- Checking that IDs are valid and unique.
- Validating dates using the DD-MM-YYYY format.
- Checking that members and trainers exist when needed.
- Preventing duplicate bookings.
- Preventing bookings when a class has reached capacity.
- Preventing deletion of records that are still linked to other records.

These checks help maintain consistency between the different sections of the application.

## 9. Object-Oriented Programming

GymFlow uses several object-oriented programming principles.

**Encapsulation:** Data is organised within classes, with fields and methods controlling access to that information.

**Inheritance:** `StrengthWorkout` and `CardioWorkout` extend the base `Workout` class.

**Polymorphism:** Different workout types can be handled through the common `Workout` type while retaining their own specific information.

**Abstraction:** The `Workout` base class provides a shared structure for the different workout types.

The project also separates responsibilities between controllers, models, services and repositories, helping keep the application organised.

## 10. How to Run the Application

### Requirements

Before running GymFlow, make sure you have:

- Java Development Kit (JDK).
- JavaFX SDK 21.0.13.1 or a compatible JavaFX setup.
- Visual Studio Code with the Java extensions installed, or another compatible Java IDE.

### Running in Visual Studio Code

1. Extract the GymFlow project folder.
2. Open the project folder in Visual Studio Code.
3. Make sure the JavaFX SDK is installed.
4. Check that the JavaFX library paths in the `.vscode` configuration point to the correct location on your computer.
5. Open `Main.java`.
6. Run the `Main` class using the Java extension.

The application should open with the GymFlow dashboard.

**Note:** The included VS Code configuration uses a local Windows JavaFX SDK path. If the project is opened on another computer, this path may need to be updated to match the installed JavaFX SDK location.

## 11. Conclusion

GymFlow provides a centralised desktop application for managing important gym activities. It brings together member management, trainer management, fitness classes, bookings, workout tracking and reporting.

The project demonstrates the use of Java, JavaFX, file handling and object-oriented programming principles. Its organised structure separates the interface, business logic and data storage, making the application easier to understand and maintain.

The application is designed to provide a straightforward way of managing gym information while keeping records organised and persistent between sessions.
