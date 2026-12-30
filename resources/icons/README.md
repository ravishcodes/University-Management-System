# Optional Image Assets

The application loads icons portably from this folder (or from `/icons/` on the classpath).
The original absolute paths (`C:\Project photos\...`) were replaced so the project runs cleanly on any machine even without these files (a styled placeholder is shown automatically if an image is missing).

To enable the full custom visuals, place your image files here using these exact names:

| File Name | Used In | Recommended Size | Original Local File |
|---|---|---|---|
| `splash.png` | `Splash.java` | 1000 x 650 | `Bennett university.png` |
| `login.png` | `Login.java` | 200 x 200 | `User.png` |
| `main.png` | `Project.java` | 1500 x 700 | `Main.png` |
| `exam.jpg` | `EnterMarks.java` | 400 x 300 | `exam.jpg` |
