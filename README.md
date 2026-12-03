# Random Password Generator

A command-line password generator written in Java. It builds a character pool from the options you choose and generates a random password using `java.security.SecureRandom`.

## Features

- Custom password length (minimum 8 characters)
- Choose which character sets to include:
  - Uppercase letters (`A-Z`)
  - Lowercase letters (`a-z`)
  - Digits (`0-9`)
  - Symbols (`!@#$%^&*()-_=+[]{};:,.<>?`)
- Input validation with a `y/n` retry loop
- Falls back to all character sets if none are selected
- Cryptographically strong randomness via `SecureRandom`

## Requirements

- Java Development Kit (JDK) 8 or newer

Check your installation:

```bash
java -version
javac -version
```

## Getting Started

Clone the repository:

```bash
git clone https://github.com/nisadastra/RandomPasswordGenerator.git
cd RandomPasswordGenerator/random
```

Compile and run:

```bash
javac password.java
java password
```

> The class name is `password` (lowercase), so the compiled file is `password.class`.

## Example

```text
enter password length:
12
is it included uppercase letter? (y/n): y
is it included lowercase letter? (y/n): y
is it included digits? (y/n): y
is it included symbols? (y/n): n
aB3kQ9mXpL2w
```

The generated password is printed as the final line.

## How It Works

1. The program asks for a password length and rejects anything shorter than 8.
2. It asks separately whether to include uppercase, lowercase, digits, and symbols.
3. `buildpool` concatenates the selected character sets into a single pool. If all options are declined, the pool defaults to every character set.
4. `randomPassword` picks characters from the pool using `SecureRandom`, which is suitable for security-sensitive values.

## Project Structure

```text
RandomPasswordGenerator/
├── LICENSE
├── README.md
└── random/
    └── password.java
```

## Notes and Limitations

- Generated passwords are **not guaranteed** to contain every selected character type; each character is picked independently from the combined pool.
- Non-numeric input at the length prompt will cause an exception, since the program uses `Scanner.nextInt()`.
- Passwords are only printed to the console and are never saved to disk.

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE) for details.
