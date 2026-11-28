# Password Generator (Java) 

A command-line password generator written in Java.
Generates secure random passwords based on user preferences.

## Features
- Custom password length (minimum 8)
- Toggle uppercase, lowercase, digits, and symbols
- Input validation (no empty character pool)
- Secure random generation (`SecureRandom`)

## Usage
```bash
javac PasswordGenerator.java
java PasswordGenerator

## Example
Password length (min 8): 12
Include uppercase? (y/n): y
Include lowercase? (y/n): y
Include digits? (y/n): y
Include symbols? (n): n

Generated password: aB3kQ9mXpL2w
Length: 12

## What I Learned
Java I/O with Scanner
SecureRandom vs Random
Input validation and control flow
Clean code with helper methods


