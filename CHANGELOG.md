# Changelog

All notable, user-facing changes to this project will be documented in this file.

The project has not yet established a tagged release history. The items below describe the functionality and improvements documented for the current repository; they do not imply that a formal release has been published.

## [Unreleased]

### Added

- Animated splash screen and database-backed administrator login.
- Student and faculty record creation, searching, viewing, printing, and updating.
- Student and faculty leave application and leave-record lookup.
- Semester-wise examination marks entry and mark-sheet viewing.
- MySQL schema and demo database seed script.
- Configurable database connection settings using environment variables or a local `config.properties` file.
- Portable icon loading with placeholder fallbacks.
- Windows and Linux/macOS build and run scripts.
- Project setup and usage documentation.

### Changed

- Database operations use parameterized `PreparedStatement` queries.
- Database resources use try-with-resources to reduce resource leaks.
- Marks entry uses a SQL transaction.
- Student and faculty forms include input validation.
- Application image paths are handled without relying on a machine-specific absolute path.
- Examination results support semester-wise viewing and calculated totals and percentages.

### Security

- Database credentials are no longer intended to be stored in source code; local configuration is excluded from version control.
- The login table's demo password storage remains plaintext as documented in the README and must not be treated as production-ready.

## Release notes

When a version is formally tagged, add a dated section here and link it to the corresponding GitHub release.
