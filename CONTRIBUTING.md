# Contributing to Hospital Management System

Thank you for considering contributing to the Hospital Management System! We welcome contributions from the community.

## 📋 Table of Contents

- [Code of Conduct](#code-of-conduct)
- [How Can I Contribute?](#how-can-i-contribute)
- [Development Setup](#development-setup)
- [Coding Standards](#coding-standards)
- [Commit Guidelines](#commit-guidelines)
- [Pull Request Process](#pull-request-process)

## Code of Conduct

This project adheres to a code of conduct. By participating, you are expected to uphold this code. Please be respectful and constructive in your interactions.

## How Can I Contribute?

### Reporting Bugs

Before creating bug reports, please check the issue list as you might find out that you don't need to create one. When you are creating a bug report, please include as many details as possible:

- **Use a clear and descriptive title**
- **Describe the exact steps to reproduce the problem**
- **Provide specific examples**
- **Describe the behavior you observed and what you expected**
- **Include screenshots if possible**
- **Mention your environment** (OS, Java version, Browser, etc.)

### Suggesting Enhancements

Enhancement suggestions are tracked as GitHub issues. When creating an enhancement suggestion, please include:

- **Use a clear and descriptive title**
- **Provide a detailed description of the suggested enhancement**
- **Explain why this enhancement would be useful**
- **List some examples of how it would be used**

### Pull Requests

- Fill in the required template
- Follow the Java coding standards
- Include appropriate test cases
- Update documentation as needed
- End all files with a newline

## Development Setup

1. **Fork and clone the repository**
   ```bash
   git clone https://github.com/yourusername/HMS_FINAL.git
   cd HMS_FINAL
   ```

2. **Set up your development environment**
   - Install JDK 17 or higher
   - Install MySQL 8.0 or higher
   - Install Apache Tomcat 10+
   - Set up your IDE (Eclipse, IntelliJ IDEA, or NetBeans)

3. **Create a feature branch**
   ```bash
   git checkout -b feature/my-new-feature
   ```

4. **Make your changes**
   - Write clean, maintainable code
   - Follow the existing code style
   - Add comments where necessary

5. **Test your changes**
   - Ensure all existing functionality still works
   - Test your new feature thoroughly
   - Check for any console errors

## Coding Standards

### Java Code Style

- Use meaningful variable and method names
- Follow camelCase for variables and methods
- Follow PascalCase for class names
- Use proper indentation (4 spaces)
- Add JavaDoc comments for public methods and classes
- Keep methods focused and concise
- Use appropriate access modifiers

```java
/**
 * Retrieves a patient by their ID.
 * 
 * @param patientId the unique identifier of the patient
 * @return Patient object or null if not found
 * @throws SQLException if database error occurs
 */
public Patient getPatientById(int patientId) throws SQLException {
    // Implementation
}
```

### JSP/HTML Style

- Use proper indentation
- Keep views clean and focused
- Separate concerns (move logic to controllers)
- Use meaningful IDs and class names
- Follow consistent naming conventions

### SQL Best Practices

- Use prepared statements to prevent SQL injection
- Use meaningful table and column names
- Properly index database tables
- Write efficient queries

## Commit Guidelines

### Commit Message Format

```
<type>(<scope>): <subject>

<body>

<footer>
```

### Type
- **feat**: A new feature
- **fix**: A bug fix
- **docs**: Documentation changes
- **style**: Code style changes (formatting, etc.)
- **refactor**: Code refactoring
- **test**: Adding or updating tests
- **chore**: Maintenance tasks

### Examples

```
feat(appointment): add appointment cancellation feature

Added ability for patients to cancel appointments
- Added cancel button in appointment list
- Created cancelAppointment method in AppointmentDAO
- Updated appointment status enum

Closes #123
```

```
fix(auth): resolve login session timeout issue

Fixed session timeout occurring prematurely
- Increased session timeout to 30 minutes
- Added session refresh on user activity

Fixes #456
```

## Pull Request Process

1. **Update your fork**
   ```bash
   git fetch upstream
   git merge upstream/main
   ```

2. **Ensure your code follows the project's coding standards**

3. **Update the README.md** with details of changes if applicable

4. **Add or update tests** as necessary

5. **Ensure all tests pass**

6. **Create a Pull Request** with a clear title and description

7. **Link any related issues** in the PR description

8. **Wait for review** - maintainers will review your PR and may request changes

9. **Make requested changes** if any

10. **Once approved**, your PR will be merged

## Testing

Before submitting a pull request, please test:

- All user authentication flows
- CRUD operations for all entities
- Form validations
- Error handling
- Cross-browser compatibility
- Mobile responsiveness

## Questions?

Feel free to open an issue with the tag `question` if you have any questions about contributing.

Thank you for contributing! 🎉
