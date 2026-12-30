# Contributing

Thank you for your interest in improving the University Management System!

This is an academic desktop application built with Core Java, Swing/AWT, JDBC, and MySQL. Contributions that improve correctness, usability, documentation, accessibility, or maintainability are welcome.

## Before you start

- Check the existing issues and pull requests to avoid duplicate work.
- For substantial changes, open an issue first to discuss the proposed approach.
- Do not include passwords, database credentials, personal data, or other secrets in commits.
- Keep changes focused and avoid unrelated refactoring.

## Development setup

1. Install JDK 17 or newer. The project is documented as tested with OpenJDK 21.
2. Install and start MySQL Server 8.0 or a compatible version.
3. Clone the repository:

   ```bash
   git clone https://github.com/ravishcodes/university-management-system.git
   cd university-management-system
   ```

4. Create the database using the supplied schema:

   ```bash
   mysql -u root -p < sql/schema.sql
   ```

5. Copy `config.properties.example` to `config.properties` and enter your local database settings. Do not commit `config.properties`.
6. Build and run using the instructions in `README.md` and the platform-appropriate scripts.

## Making a change

1. Create a branch from `main`:

   ```bash
   git switch -c feature/short-description
   ```

2. Make the smallest reasonable change.
3. Follow the existing Java style and keep database access parameterized with `PreparedStatement`.
4. Close JDBC resources reliably (for example, with try-with-resources).
5. Update documentation when setup steps, behaviour, or dependencies change.
6. Test the affected functionality locally. For database-related changes, test against a local development database with non-sensitive sample data.

## Before submitting a pull request

- Confirm the project builds using the documented build process.
- Test the changed screen or workflow where practical.
- Check that no credentials, local configuration, compiled classes, logs, or personal data are included.
- Describe what changed, why it changed, and how it was tested.
- Include screenshots for visible UI changes when useful, ensuring they contain no personal or sensitive information.

## Pull requests

Open a pull request against `main`. Complete the pull request template and respond constructively to review feedback. A pull request may be revised before it is merged.

## Questions

For questions about contributing, open a GitHub issue with the appropriate label. Do not post security vulnerabilities or secrets in public issues; follow `SECURITY.md` instead.
