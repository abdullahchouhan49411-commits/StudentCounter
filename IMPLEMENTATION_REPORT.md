# StudentCounter — Implementation Report

## Student Information
- **Name:** Abdullah Khan Chouhan
- **SAP ID:** 70147347
- **Section:** 7W

## Project
StudentCounter is an Android application built with Java and XML layouts. It accepts a student's name and section, assigns sequential student IDs, stores records in Firebase Cloud Firestore, and displays registered students using RecyclerView.

## Implemented features
- Student name and section input.
- Empty-field validation before saving.
- Sequential IDs such as `Student-01`, `Student-02`.
- Firestore transaction reads the counter, writes the student record, and increments the counter atomically.
- Student records stored in the `students` collection.
- Counter stored at `counters/studentCounter` in `nextNumber`.
- RecyclerView with StudentAdapter to display registered students.
- Success and error feedback using Toast messages.

## Main source files
- `MainActivity.java`: validation, Firestore transaction, and student loading.
- `StudentAdapter.java`: RecyclerView row binding.
- `StudentFormActivity.java`: separate registration form activity.
- `activity_main.xml`: main screen.
- `activity_student_form.xml`: separate form layout.
- `AndroidManifest.xml`: app activities and launcher configuration.

## Firestore data model
- Collection: `students`; each document ID is the generated student ID and contains `name` and `section`.
- Counter document: `counters/studentCounter`; field `nextNumber` stores the next ID number.

## Verification and testing
The repository source code contains the core validation, sequential ID, Firestore transaction, and RecyclerView implementation. The following runtime checks must be completed on the configured Firebase project/device before claiming full runtime verification:
1. Save a first student and confirm `Student-01`.
2. Save a second student and confirm `Student-02`.
3. Restart the app and confirm the counter continues.
4. Try empty name and empty section separately.
5. Confirm records appear in the app and Firebase Console.
6. Confirm Gradle build succeeds and Firestore Security Rules allow the intended operations.

## Submission notes
Add screenshots of the running app and Firebase records if required by the instructor. Review Firestore Security Rules. Do not publish real Firebase configuration or credentials in a public repository; keep `google-services.json` private/local and ensure it is excluded from public commits.

---
Prepared as project documentation from the repository source. This report does not claim that runtime tests have been performed unless supported by separate test evidence.
