# HospitalManagementSystem

A Java console application demonstrating data abstraction, encapsulation, inheritance,
polymorphism, validation and object relationships. The sample people, appointments and amounts
are fictional. The application is for an educational assignment; it stores data in memory only.

## Requirements
- IntelliJ IDEA and JDK 21 (or a compatible newer JDK).
- No external Java libraries or database.

## Run in IntelliJ IDEA

1. Extract this project folder and open **HospitalManagementSystem** in IntelliJ IDEA.
2. Set the Project SDK to JDK 21 in File → Project Structure.
3. If needed, right-click the `src` folder, then choose **Mark Directory as → Sources Root**.
4. Open `src/hospital/Main.java` and click the green Run button next to `main`.
5. To run the automated tests, mark `tests` as **Test Sources Root**, then run
   `tests/hospital/HospitalTests.java`.

Alternatively, from the project root use the JDK terminal:

```bash
javac -d out src/hospital/*.java tests/hospital/*.java
java -cp out hospital.Main
java -cp out hospital.HospitalTests
```

## Classes and relationships

| Class | Responsibility |
|---|---|
| Person | Base class with unique shared IDs, name and age validation. |
| Patient | Diagnosis, validated balance operations; implements Billable. |
| Doctor | Specialization and salary validation. |
| Department | Aggregates existing doctors via a Doctor array. |
| Appointment | Associates an existing patient and doctor, owns its details. |
| AppointmentDetails | Immutable date, time and room. |
| Billable | Interface defining addCharge and payBill. |
| Main | Sample data, polymorphism demonstration, search and console menu. |

### OOP concepts

- **Encapsulation:** private fields and validated public methods control object state.
  ID and patient balance have no public setter. Invalid changes are rejected without changing
  the original value.
- **Inheritance:** Patient and Doctor extend Person. Person is their direct superclass; Object is
  their indirect superclass. The shared static ID generator allocates a different ID for each person.
- **Access modifiers:** subclass toString methods use protected id directly but read inherited private
  fields via getters. The package-private Person.isNonBlank helper is called in other classes
  in the hospital package. Patient.isValidAmount is a private validation helper.
- **Overriding and polymorphism:** displayInfo and Object.toString are overridden. Main calls
  displayInfo for Patient and Doctor instances through common Person references in a Person array.
- **Abstraction:** the Billable interface declares the two billing operations; Patient implements
  the business logic and Main uses a Billable reference.
- **Aggregation:** Department holds a Doctor array. Copying the array protects its structure,
  but its element references still point to the existing doctors.
- **Association:** Appointment stores references to an existing patient and doctor. An updated
  doctor's specialization appears in the appointment and department because the referenced
  doctor is the same object.
- **Composition:** Appointment constructs its own AppointmentDetails object. The reference is
  private and final; the owned object is not exposed or replaced.

## Menu

| Option | Action |
|---|---|
| 1 | Display all patients |
| 2 | Display all doctors |
| 3 | Display departments and their doctors |
| 4 | Display appointments and details |
| 5 | Find a person by ID |
| 6 | Add a patient charge |
| 7 | Pay a patient bill |
| 8 | Update a doctor's specialization |
| 0 | Exit |

On startup the program demonstrates polymorphism and changes Doctor #4 from General Practice
to Family Medicine, displaying the appointment before and after. IDs 1–3 are patients and
IDs 4–6 are doctors on a fresh run. For example, choose 6, enter patient ID 1 and amount
2000; then choose 7, ID 1 and amount 3000. The starting balance of 5000 finishes at 4000.

## UML and test evidence

- [UML class diagram](docs/class-diagram.png)
- [Test scenarios and actual results](docs/test-results.md)
- [Automated test output](docs/test-output.txt)
- [Test source](tests/hospital/HospitalTests.java)

## Design decisions / limitations

- Validated setters return boolean so the caller can report success or rejection.
- Date, time and room are nonblank strings (calendar-format validation is not required).
  Invalid appointment details, invalid department input or missing people are rejected
  via IllegalArgumentException during construction.
- Money is stored as double, as required by the assignment, and displayed with two decimal places.
  A real financial application would use exact decimal arithmetic.
- This demo has no persistence, authentication or real medical records.

## GitHub submission

Create a new empty public repository named **HospitalManagementSystem** on your GitHub account.
Do not add a second README during repository creation. Use the repository's HTTPS URL in the
terminal (replace YOUR_USERNAME with your actual GitHub username):

```bash
git init
git add .
git commit -m "Implement hospital management system"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/HospitalManagementSystem.git
git push -u origin main
```

If Git asks for an author name/email, configure your own Git identity before committing.
Verify the source, README, UML, and test evidence appear in GitHub. Submit the public
repository URL through the LMS; the ZIP file itself is not the submission.
