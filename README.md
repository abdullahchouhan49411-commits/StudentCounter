# StudentCounter

A native Android application built with Java that registers students, assigns sequential student IDs, and stores student records in Firebase Cloud Firestore.

## Features

- Enter a student's name and section.
- Validate that both fields are filled before saving.
- Generate sequential IDs in the format `Student-01`, `Student-02`, and so on.
- Store student records in the Firestore `students` collection.
- Store the next ID value in `counters/studentCounter`.
- Display the registered students in a RecyclerView.
- Disable the Save button while the Firestore transaction is running to reduce accidental duplicate submissions.

## Tech stack

- Java
- Android SDK (compile/target SDK configured in the app module)
- AndroidX AppCompat
- AndroidX RecyclerView
- Firebase Cloud Firestore
- Gradle Kotlin DSL

## Firebase setup

1. Create or select a Firebase project in the Firebase Console.
2. Register an Android app using the application ID `com.example.studentcounter`.
3. Download the Firebase configuration file named `google-services.json`.
4. Place it in the `app/` directory (next to `app/build.gradle.kts`).
5. Enable Cloud Firestore in the Firebase Console.
6. Configure Firestore Security Rules for your intended testing/deployment environment. Do not use open production rules.
7. Sync the project with Gradle and run it on an Android device or emulator with network access.

**Security note:** Do not commit a real `google-services.json` file or credentials to a public repository. Keep the configuration file local and add it to `.gitignore`. If a real configuration file has already been published, review Firebase/API-key restrictions and rotate any exposed secrets where applicable.

## Firestore data structure

Student documents are stored in the `students` collection. Each document ID is the generated student ID:

```text
students/
  Student-01/
    name: "Example Student"
    section: "A"
  Student-02/
    name: "Another Student"
    section: "B"

counters/
  studentCounter/
    nextNumber: 3
```

The app uses a Firestore transaction to read the counter, write the student document, and increment `nextNumber` together. This helps prevent two simultaneous saves from receiving the same ID.

## Main source files

- `app/src/main/java/com/example/studentcounter/MainActivity.java` — main screen, validation, Firestore transaction, and student loading.
- `app/src/main/java/com/example/studentcounter/StudentAdapter.java` — binds student data to RecyclerView rows.
- `app/src/main/java/com/example/studentcounter/StudentFormActivity.java` — separate student form activity (not currently configured as the launcher activity).
- `app/src/main/res/layout/activity_main.xml` — main screen layout.
- `app/src/main/res/layout/activity_student_form.xml` — separate form layout.
- `app/src/main/AndroidManifest.xml` — declares activities and the launcher activity.

## Build and run

1. Open the project in Android Studio.
2. Add your own `app/google-services.json` as described above.
3. Allow Gradle to sync.
4. Run the `app` configuration on an emulator or Android device.

A successful build and Firebase run have not been independently verified as part of this repository documentation. Check the Android Studio Build output and test Firestore read/write permissions before submission.

## Suggested test checklist

- [ ] Save a student with both fields completed.
- [ ] Confirm the first ID is `Student-01` in a fresh Firestore database.
- [ ] Save a second student and confirm the ID increments.
- [ ] Confirm both records appear in the list.
- [ ] Restart the app and confirm previously saved records remain in Firestore and are loaded again.
- [ ] Try saving with the name empty.
- [ ] Try saving with the section empty.
- [ ] Test with network disabled and confirm an understandable error is shown.

## Current implementation notes

- The main activity loads students with a one-time Firestore query when the activity starts and after a successful save; it does not use a real-time snapshot listener.
- The separate `StudentFormActivity` duplicates save logic but is not currently linked from the main screen.
- Configure Firestore Security Rules before deployment. Client-side validation is not a substitute for server-side security rules.


## Student submission details

| Field | Value |
|---|---|
| Name | Abdullah Khan Chouhan |
| SAP ID | 70147347 |
| Section | 7W |

