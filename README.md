🧑‍🎓 Student Record Management System
🚀 A simple Java CLI-based CRUD application for managing student data.

🎯 Objective

The Student Record Management System is a menu-driven Java application that performs:

➕ Adding new students

👀 Viewing student records

✏️ Updating existing details

❌ Deleting students

This project demonstrates Object-Oriented Programming (OOP) concepts using Java.
--------------------------------------------------------------------------------

⚙️ Features

✅ Add new student records
✅ View all student data
✅ Update student name, marks, or both
✅ Delete specific student records
✅ Auto-generated unique Student IDs
IDs

🧩 Why Auto ID Generator?
In the Student class, a static counter automatically generates unique IDs:

private static int idcounter = 1;
this.id = String.valueOf(idcounter++);


💡 Purpose:

Ensures each student has a unique identifier

Avoids manual entry or duplicate IDs

Makes update and delete operations reliable

Simulates database auto-increment primary key behavior



🧠 Concepts Practiced

| Concept              | Description                                     |
| -------------------- | ----------------------------------------------- |
| **Encapsulation**    | Student fields are private with getters/setters |
| **Static Variables** | Used for ID auto-increment                      |
| **ArrayList**        | Stores all student objects dynamically          |
| **Scanner Input**    | Handles user interaction                        |
| **Switch Case**      | For menu-driven control flow                    |



🏗️ Class Overview
🔹 Student Class

Handles:

Properties: id, name, marks

Auto ID generation logic

Getters/Setters

toString() for clean display

🔹 StudentMarks Class

Handles:

Menu options (Add, View, Update, Delete)

User input

Data storage using ArrayList<Student>

>

📜 Menu Options

---------Student Record Management System-----------

1. Add Students
2. View Students
3. Update Students
4. Delete Students
5. Exit

▶️ How to Run

Open Terminal / Command Prompt

Navigate to your Java file directory

Compile and Run:

javac StudentMarks.java
java StudentMarks

---------Student Record Management System-----------

1. Add Students
2. View Students
3. Update Students
4. Delete Students
5. Exit
Enter your choice: 1
Enter the Student name: Ramya
Enter the Student marks: 89.5
Student record successfully added!

🧪 Sample Output
Enter your choice: 2
-----List Of Students------
ID:1 
Name:Ramya 
Marks:89.5
---------Student Record Management System-----------

1.Add Students
2.view Students
3.Update Students
4.Delete Students
5.Exit
Enter your choice
3
Enter the Student Id to update:
1
enter the choice to update:
1.Name
2.Marks
3.Both
1
Enter new Name:
Nani
Record Update Successfully

---------Student Record Management System-----------

1.Add Students
2.view Students
3.Update Students
4.Delete Students
5.Exit
Enter your choice
2

-----List Of Students------
ID:1
Name:Nani
Marks:367.0

---------Student Record Management System-----------

1.Add Students
2.view Students
3.Update Students
4.Delete Students
5.Exit
Enter your choice
1
Enter the Student name:
Chinna
Enter the Student marks:
234
Student record are successfully added

---------Student Record Management System-----------

1.Add Students
2.view Students
3.Update Students
4.Delete Students
5.Exit
Enter your choice
2

-----List Of Students------
ID:1
Name:Nani
Marks:367.0
ID:2
Name:Chinna
Marks:3234.0

---------Student Record Management System-----------

1.Add Students
2.view Students
3.Update Students
4.Delete Students
5.Exit
Enter your choice
4
Enter the Student Id to delete:
2
Record deleted Successfully

---------Student Record Management System-----------

1.Add Students
2.view Students
3.Update Students
4.Delete Students
5.Exit
Enter your choice
2

-----List Of Students------
ID:1
Name:Nani
Marks:367.0

---------Student Record Management System-----------

1.Add Students
2.view Students
3.Update Students
4.Delete Students
5.Exit
Enter your choice
5
Exsting.....Thankyou


💡 Example Use Case

| Action             | Description                                       |
| ------------------ | ------------------------------------------------- |
| **Add Student**    | User inputs name & marks → system assigns auto ID |
| **Update Student** | Modify name or marks by ID                        |
| **Delete Student** | Remove record by ID                               |
| **View Students**  | Displays all stored student data                  |


🔮 Future Enhancements

✨ Add file handling to save and load student data
✨ Implement search by name or ID
✨ Add sorting (by marks, name, or ID)
✨ Connect to MySQL database for persistence


🧑‍💻 Technologies Used

Language: Java ☕
IDE: VS Code 
Libraries: java.util.* (ArrayList, Scanner)

🧾 Project Outcome
---------------------------------------------
By completing this project, you’ll understand:
How CRUD operations work
How to design and implement OOP-based systems
How to manage user input and display data effectively

👨‍🏫 Author
----------------------------------------------------
👤 Subramanyam Vaari Ramya
🎓 Java Developer Intern
💻 Project: Student Record Management System
📚 Tech Stack: Java | CLI | Collections | OOP

🌟 License
-------------------------------------------------------------------
This project is open-source and free to use for educational purposes.
