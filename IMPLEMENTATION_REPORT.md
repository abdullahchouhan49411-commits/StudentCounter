# StudentCounter — Assignment 04 Implementation Report

## Student Information
- **University:** The University of Lahore
- **Department:** Software Engineering
- **Course:** Mobile Application Development (CS02310)
- **Assignment:** 04
- **Semester:** Fall 2026
- **Name:** Abdullah Khan Chouhan
- **SAP ID:** 70147347
- **Section:** 7W

## Project Description
StudentCounter is an Android application developed with Java and XML layouts. It is designed to accept a student's name and section, assign a sequential student ID, store the record in Firebase Cloud Firestore, and display saved students using a RecyclerView.

## Implemented Features (as represented by the project source)
- Student name and section input.
- Empty-field validation before saving.
- Sequential IDs in the format `Student-01`, `Student-02`, and so on.
- Firestore transaction-based counter allocation.
- Student records stored in the `students` collection.
- Counter stored at `counters/studentCounter` using the `nextNumber` field.
- RecyclerView display using `StudentAdapter`.
- Success and error feedback using Toast messages.

## Main Source Files
- `MainActivity.java`: validation, Firestore transaction, and student loading.
- `StudentAdapter.java`: RecyclerView row binding.
- `StudentFormActivity.java`: student registration form activity.
- `activity_main.xml`: main screen layout.
- `activity_student_form.xml`: registration form layout.
- `AndroidManifest.xml`: app activities and launcher configuration.

## Firestore Data Model
- **Collection:** `students`
- **Student document ID:** generated sequential ID, e.g. `Student-01`
- **Student fields:** `name` and `section`
- **Counter document:** `counters/studentCounter`
- **Counter field:** `nextNumber`

The intended counter approach uses a Firestore transaction so concurrent allocation can be handled atomically and the next number is persisted remotely rather than being reset when the app is closed.

## Testing Status — Important
The student does not have access to a physical Android phone or an Android emulator. Therefore the following runtime tests have **NOT BEEN VERIFIED** in a running app:

| Assignment test case | Actual status |
|---|---|
| Save three students and confirm Student-01, Student-02, Student-03 | Not verified — no runtime device/emulator |
| Close/reopen app and confirm next ID is Student-04 | Not verified — persistence not runtime-tested |
| Display all saved student records from Firestore | Not verified — live read not runtime-tested |
| Submit an empty field and confirm validation blocks saving | Not verified — UI behavior not runtime-tested |

A successful Gradle build/APK generation was previously reported by the student. This is build evidence only; it does not prove live Firestore writes, reads, or app-restart persistence.

## Screenshots and Illustrations
Any designed UI image labelled **“Illustrative UI Mockup — Not Captured From a Running App”** is a visual concept only. It is not a real Android Studio emulator/device screenshot and must not be treated as runtime proof. Similarly, sample student names and IDs in an illustration are examples, not verified Firebase documents.

Genuine evidence still required if the instructor specifically asks for runtime proof:
1. Running input screen.
2. Running student-list screen.
3. Firebase Console showing actual saved student documents and fields.
4. Evidence that the next ID continues after app restart.

## GitHub and Firebase Configuration
Repository: https://github.com/abdullahchouhan49411-commits/StudentCounter

The repository contains Android project files and an APK. To run the project with a Firebase project, provide the matching `google-services.json` locally in the app module. Do not commit `google-services.json`, `local.properties`, API keys, passwords, or signing credentials to a public repository. Firebase Security Rules must permit the intended authenticated/authorized operations.

## Issue Encountered and Resolution
The main limitation was the absence of a physical Android device or emulator. The project source and previously generated APK are available in the repository, but the app could not be launched for live testing. The report therefore records runtime tests as not verified instead of presenting invented results.

## Conclusion
The repository documents the StudentCounter source structure and its Firestore-backed sequential-ID design. Build/APK availability has been reported, while end-to-end runtime behavior and Firebase test cases remain unverified due to the lack of an Android device/emulator. Any illustrative mockups are clearly distinguished from genuine runtime evidence.
