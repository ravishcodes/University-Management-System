# Security Policy

## Supported versions

This is an academic desktop application. Security fixes are considered for the current version maintained on the `main` branch. Older snapshots may not receive fixes.

## Reporting a vulnerability

Please do not report exploitable security vulnerabilities in public GitHub issues.

Instead, use GitHub's **Report a vulnerability** option in the repository's **Security** tab if private vulnerability reporting is enabled. If that option is unavailable, contact the repository maintainer privately through the contact method listed on their GitHub profile.

When reporting an issue, include:

- A clear description of the potential vulnerability.
- Steps to reproduce it, if safe to provide.
- The affected file, feature, or component.
- The potential impact.
- Any suggested mitigation.

Please allow reasonable time for the issue to be reviewed before publicly disclosing details.

## Security considerations

- Never commit `config.properties`, `.env` files, database passwords, API keys, or other secrets.
- Use `config.properties.example` only as a template with placeholder values.
- Use local development credentials and non-sensitive sample data.
- The project is intended for academic demonstration, not production deployment.
- The current README notes that demo login passwords are stored as plain text. This is not suitable for production; a production system should use a modern password-hashing algorithm such as Argon2id or bcrypt.
- SQL queries should use parameterized `PreparedStatement` calls.
- Review third-party JAR dependencies and their licensing before redistribution or upgrades.
