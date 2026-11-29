# tech-gadget-store-ca2

I chose a department store that sellstech gadgets. 
I built a Java terminal application to help staff find colleagues
across departments. For example, if a customer needs help with a faulty laptop,
a staff member can look up a colleague by name and check their role and department.

## What the program does

- Loads 46 employee records from the supplied `Applicants_Form.txt` file.
- Uses recursive merge sort to arrange all employees alphabetically by full name
  and displays the first 20.
- Uses recursive binary search to find an employee by name and display their
  manager type and department.
- Lets the user add an employee by entering a name and choosing a valid role
  and an existing department. New employees can be searched during the same session.
- Builds a binary tree in level order and displays the hierarchy, its height
  and its total number of employees.

The project uses Model–View–Controller (MVC) to organise the code.
`ConsoleView` handles terminal input and output, `DirectoryController` coordinates
the menu actions, and `EmployeeDirectory` manages the employee records.

## How to run it

With a Java Development Kit (JDK) installed, open a terminal in the project folder
that contains `sources.txt` and `Applicants_Form.txt`. Run these commands:

```text
javac -d out "@sources.txt"
java -cp out Main
```

When prompted for the employee filename, enter `Applicants_Form.txt`.
The program should report `Loaded 46 employees.` and display the main menu.
