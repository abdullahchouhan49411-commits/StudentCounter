# StudentCounter

**Course:** CS02310 - Mobile Application Development (The University of Lahore)
**Assignment:** 04 - Firebase Cloud Firestore Student Counter Application
**Student:** Abdullah Khan Chouhan | **SAP ID:** 70147347 | **Section:** 7W

## Objective
Build an Android app that saves student records in Firebase Cloud Firestore with sequential document IDs
(`Student-01`, `Student-02`, `Student-03`, ...) and displays all saved students.

## Features
- Input fields for **Student Name** and **Section**, with a **Save Student** button.
- **Validation:** nothing is saved if a field is empty; a message is shown.
- **Sequential IDs** (`Student-01`, `Student-02`, ...) in the `students` collection.
- **Persistent counter** stored in Firestore (`counters/studentCounter`, field `nextNumber`), so numbering continues after the app is closed and reopened.
- Success/failure messages; fields are cleared after a successful save.
- **Registered Students** list (RecyclerView) showing ID, name and section, with empty-list and error messages.

## Tools and Technologies
Android Studio, Java, XML layouts, RecyclerView, Firebase Cloud Firestore, Git/GitHub.

## How the counter works
Saving runs a Firestore **transaction**: it reads `nextNumber` (default 1), builds the ID with `String.format("Student-%02d", n)`,
writes `students/Student-XX`, and writes `nextNumber + 1`. Both writes happen together, so the counter only increases when the student write succeeds.

## Setup Steps
1. Clone the repository and open it in Android Studio.
2. Create your own Firebase project and enable **Cloud Firestore**.
3. Add an Android app in Firebase with package name `com.example.studentcounter` and download **`google-services.json`**.
4. **Place `google-services.json` inside the `app/` folder** (`app/google-services.json`). This file is private and is **not** included in this repository.
5. Sync Gradle, then run the app on an emulator or Android phone with internet access.

> Firestore test-mode rules were used for development only. Test mode is **not** suitable for a production app.

## Screenshots (running application)
Photos of the phone screen were enhanced for readability (contrast and brightness only).

| Validation (empty fields) | Student list after reopening the app |
|---|---|
| ![Validation](screenshots/01-validation-message.jpg) | ![List](screenshots/02-student-list-after-restart.png) |

**Firebase Console**

![Students collection](screenshots/03-firestore-students-collection.png)
![Student-05](screenshots/04-firestore-student-05.png)
![Counter before restart](screenshots/05-counter-nextNumber-6.png)
![Counter after restart](screenshots/06-counter-nextNumber-7.png)

## Testing Summary
| Test | Result |
|---|---|
| Save 3+ students (Student-01, 02, 03) | Passed |
| Close and reopen app, save another (sequence continues) | Passed (Student-06, counter 6 to 7) |
| Student display screen shows all records | Passed |
| Empty field validation | Passed |
